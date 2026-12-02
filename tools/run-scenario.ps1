# Loads a plugin jar on a real server, runs a fixed console script, and captures
# everything the server said. Diff two runs to prove behavioural equivalence.
#
# Usage: pwsh -File tools/run-scenario.ps1 -Jar <plugin.jar> -Out <capture.txt> [-Mc 1.8.8]
param(
    [Parameter(Mandatory = $true)][string]$Jar,
    [Parameter(Mandatory = $true)][string]$Out,
    [string]$Mc = '1.8.8'
)

$ErrorActionPreference = 'Stop'

$root = Split-Path -Parent $PSScriptRoot
$runDir = Join-Path $root 'run'
$plugins = Join-Path $runDir 'plugins'

New-Item -ItemType Directory -Force -Path $runDir | Out-Null
New-Item -ItemType Directory -Force -Path $plugins | Out-Null

# Fresh state every run so config generation is comparable.
Remove-Item -Recurse -Force (Join-Path $runDir 'logs') -ErrorAction SilentlyContinue
Remove-Item -Recurse -Force (Join-Path $plugins 'GadgetsMenu') -ErrorAction SilentlyContinue
Get-ChildItem $plugins -Filter '*.jar' | Remove-Item -Force -ErrorAction SilentlyContinue
Copy-Item -Force $Jar (Join-Path $plugins 'GadgetsMenu.jar')
Set-Content -Path (Join-Path $runDir 'eula.txt') -Value 'eula=true' -Encoding ASCII

$serverJar = Join-Path $env:USERPROFILE ".gradle\caches\run-task-jars\paper\jars\$Mc"
$serverJar = Get-ChildItem $serverJar -Filter '*.jar' | Select-Object -First 1 -ExpandProperty FullName
if (-not $serverJar) { throw "No cached Paper jar for $Mc" }

# Same command list for both runs; 'stop' last so gathering finishes cleanly.
$script = @(
    'gmenu about'
    'gmenu help'
    'gmenu help 2'
    'gmysteryboxes help'
    'gmysteryboxes check'
    'mysterydust help'
    'mysterydust check'
    'gmenu reload confirm'
    'stop'
) -join "`n"

$scriptFile = Join-Path $env:TEMP ('scenario-' + [guid]::NewGuid().ToString('N') + '.txt')
Set-Content -Path $scriptFile -Value $script -Encoding ASCII

$stdout = Join-Path $env:TEMP ('scenario-out-' + [guid]::NewGuid().ToString('N') + '.txt')
$stderr = Join-Path $env:TEMP ('scenario-err-' + [guid]::NewGuid().ToString('N') + '.txt')

$psi = @{
    FilePath               = 'C:\Program Files\Zulu\zulu-21\bin\java.exe'
    ArgumentList           = "-DPaper.IgnoreJavaVersion=true -Ddisable.watchdog=true -jar `"$serverJar`" nogui"
    WorkingDirectory       = $runDir
    RedirectStandardInput  = $scriptFile
    RedirectStandardOutput = $stdout
    RedirectStandardError  = $stderr
    NoNewWindow            = $true
    Wait                   = $true
}
Start-Process @psi

# Normalise volatile noise: timestamps, ports, addresses, generation seeds.
$lines = Get-Content $stdout -ErrorAction SilentlyContinue
$clean = foreach ($l in $lines) {
    $x = $l
    $x = $x -replace '^\[\d{2}:\d{2}:\d{2}', '[TIME]'
    $x = $x -replace 'Seed: -?\d+', 'Seed: N'
    $x = $x -replace 'Done \(\d+\.\d+s\)', 'Done (Ns)'
    $x = $x -replace '\(took \d+ms\)', '(took Nms)'
    $x = $x -replace 'Preparing spawn area: \d+%', 'Preparing spawn area: N%'
    $x = $x -replace 'Date Modified: .*', 'Date Modified: N'
    $x = $x -replace 'Running Java [\d._]+', 'Running Java N'
    $x
}
$clean | Set-Content -Encoding UTF8 $Out

Remove-Item -Force $scriptFile, $stdout, $stderr -ErrorAction SilentlyContinue
Write-Host ("captured {0} lines -> {1}" -f $clean.Count, $Out)
