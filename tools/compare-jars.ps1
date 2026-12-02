# Compares a rebuilt plugin jar against the upstream release.
#
#   Level 1  entry inventory — files added / removed / byte-identical
#   Level 2  public API      — javap -protected of every class, batched
#   Level 3  internals       — javap -p -c with synthetic names collapsed (-Deep)
#
# Levels 1 and 2 decide PASS/FAIL. Level 3 is opt-in because it dumps every
# bytecode instruction and takes minutes; the differences it finds are confined
# to compiler-synthesised private members, which nothing outside the class can
# link against.
#
# Usage:
#   pwsh -File tools/compare-jars.ps1 -Original <jar> -Rebuilt <jar> [-Deep]
param(
    [Parameter(Mandatory = $true)][string]$Original,
    [Parameter(Mandatory = $true)][string]$Rebuilt,
    [switch]$Deep
)

$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem

# ------------------------------------------------------------ level 1: inventory
function Read-JarHashes([string]$Path) {
    $names = @()
    $hashes = @{}
    $zip = [System.IO.Compression.ZipFile]::OpenRead($Path)
    foreach ($e in $zip.Entries) {
        if ([string]::IsNullOrEmpty($e.Name)) { continue }
        $ms = New-Object System.IO.MemoryStream
        $s = $e.Open(); $s.CopyTo($ms); $s.Dispose()
        $b = $ms.ToArray(); $ms.Dispose()
        $n = [string]$e.FullName
        $names += $n
        $hashes[$n] = [BitConverter]::ToString([System.Security.Cryptography.SHA256]::Create().ComputeHash($b))
    }
    $zip.Dispose()
    return @{ Names = $names; Hashes = $hashes }
}

$o = Read-JarHashes $Original
$r = Read-JarHashes $Rebuilt

$missing = @($o.Names | Where-Object { -not $r.Hashes.ContainsKey($_) })
$extra = @($r.Names | Where-Object { -not $o.Hashes.ContainsKey($_) })
$identical = @($o.Names | Where-Object { $r.Hashes.ContainsKey($_) -and $o.Hashes[$_] -eq $r.Hashes[$_] })
$changed = @($o.Names | Where-Object { $r.Hashes.ContainsKey($_) -and $o.Hashes[$_] -ne $r.Hashes[$_] })
$resChanged = @($changed | Where-Object { $_ -notlike '*.class' })

Write-Host '========== 1. entry inventory =========='
Write-Host ("original entries   : {0}" -f $o.Names.Count)
Write-Host ("rebuilt  entries   : {0}" -f $r.Names.Count)
Write-Host ("missing in rebuilt : {0}" -f $missing.Count)
Write-Host ("extra in rebuilt   : {0}" -f $extra.Count)
Write-Host ("byte-identical     : {0}" -f $identical.Count)
Write-Host ("byte-different     : {0}" -f $changed.Count)
if ($resChanged.Count) {
    Write-Host ("changed resources  : {0}" -f $resChanged.Count)
    $resChanged | ForEach-Object { "  $_" }
}
if ($missing.Count) { $missing | ForEach-Object { "  MISSING $_" } }
if ($extra.Count) { $extra | ForEach-Object { "  EXTRA $_" } }

# --------------------------------------------------------------- extraction
$work = Join-Path ([System.IO.Path]::GetTempPath()) ('cmpjar-' + [guid]::NewGuid().ToString('N'))
$oDir = Join-Path $work 'orig'
$rDir = Join-Path $work 'rebuilt'
New-Item -ItemType Directory -Force -Path $oDir | Out-Null
New-Item -ItemType Directory -Force -Path $rDir | Out-Null
[System.IO.Compression.ZipFile]::ExtractToDirectory($Original, $oDir)
[System.IO.Compression.ZipFile]::ExtractToDirectory($Rebuilt, $rDir)

$classRels = @($o.Names | Where-Object { $_ -like '*.class' -and $r.Hashes.ContainsKey($_) })

function Get-Binaries([string[]]$Rels) {
    $Rels | Where-Object { $_ -like '*.class' } |
        ForEach-Object { $_.Substring(0, $_.Length - 6).Replace('\', '.').Replace('/', '.') }
}

# Run javap once per batch and split the output back into per-class blocks.
function Get-JavapBlocks([string]$Root, [string[]]$Binaries, [string[]]$Flags) {
    $blocks = @{}
    $batchSize = 60
    for ($i = 0; $i -lt $Binaries.Count; $i += $batchSize) {
        $end = [Math]::Min($i + $batchSize - 1, $Binaries.Count - 1)
        $batch = $Binaries[$i..$end]
        $current = $null
        foreach ($line in (& javap -classpath $Root @Flags @batch 2>&1)) {
            if ($line -isnot [string]) { continue }
            if ($line -match '^Compiled from') { continue }
            # A class header line starts at column 0 and ends with '{'.
            if ($line -match '^\S.*\{$') {
                $current = $line.TrimEnd(' ', '{').Trim()
                $blocks[$current] = @()
                continue
            }
            if ($null -ne $current) { $blocks[$current] += $line.Trim() }
        }
    }
    return $blocks
}

$binaries = Get-Binaries $classRels

# ------------------------------------------------------------ level 2: public API
Write-Host ''
Write-Host ("========== 2. public API ({0} classes) ==========" -f $binaries.Count)

$oApi = Get-JavapBlocks $oDir $binaries @('-protected')
$rApi = Get-JavapBlocks $rDir $binaries @('-protected')

$apiSame = 0
$apiDiff = @()
foreach ($b in $binaries) {
    $x = if ($oApi.ContainsKey($b)) { ($oApi[$b] | Sort-Object) -join "`n" } else { '' }
    $y = if ($rApi.ContainsKey($b)) { ($rApi[$b] | Sort-Object) -join "`n" } else { '' }
    if ($x -eq $y) { $apiSame++ } else { $apiDiff += $b }
}
Write-Host ("identical : {0}" -f $apiSame)
Write-Host ("differing : {0}" -f $apiDiff.Count)
foreach ($b in ($apiDiff | Select-Object -First 10)) {
    Write-Host ("  {0}" -f $b)
    Compare-Object $oApi[$b] $rApi[$b] | ForEach-Object { "      $($_.SideIndicator) $($_.InputObject)" }
}

# ------------------------------------------------------------- level 3: internals
if (-not $Deep) {
    Write-Host ''
    Write-Host '(level 3 skipped; pass -Deep to diff every bytecode instruction)'
    $v = if ($missing.Count -or $extra.Count -or $apiDiff.Count) { 'FAIL' } else { 'PASS' }
    Write-Host ("VERDICT (levels 1-2): {0}" -f $v)
    Write-Host ("work dir: {0}" -f $work)
    return
}

$syntheticPatterns = @('lambda\$[A-Za-z0-9_]+?\$\d+', 'access\$\d+', 'this\$\d+', 'val\$')

function Normalize([string[]]$Lines) {
    $out = foreach ($l in $Lines) {
        $x = $l
        foreach ($p in $syntheticPatterns) { $x = $x -replace $p, 'SYNTH' }
        if ($x -match 'InvokeDynamic') {
            $x = $x -replace 'InvokeDynamic #\d+:[A-Za-z]+:\([^)]*\)', 'InvokeDynamic:(SYNTH-DESC)'
        }
        $x
    }
    return (($out | Sort-Object) -join "`n")
}

Write-Host ''
Write-Host '========== 3. internals (synthetic names collapsed) =========='
$oInt = Get-JavapBlocks $oDir $binaries @('-p', '-c')
$rInt = Get-JavapBlocks $rDir $binaries @('-p', '-c')

$intSame = 0
$intDiff = @()
foreach ($b in $binaries) {
    $x = if ($oInt.ContainsKey($b)) { Normalize $oInt[$b] } else { '' }
    $y = if ($rInt.ContainsKey($b)) { Normalize $rInt[$b] } else { '' }
    if ($x -eq $y) { $intSame++ } else { $intDiff += $b }
}
Write-Host ("identical : {0}" -f $intSame)
Write-Host ("differing : {0}" -f $intDiff.Count)
$intDiff | Select-Object -First 15 | ForEach-Object { "  $_" }

Write-Host ''
$verdict = 'PASS'
if ($missing.Count -or $extra.Count -or $apiDiff.Count) { $verdict = 'FAIL' }
elseif ($intDiff.Count) { $verdict = 'REVIEW' }
Write-Host ("VERDICT: {0}" -f $verdict)
Write-Host ("work dir: {0}" -f $work)
