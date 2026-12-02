package de.robingrether.idisguise.disguise;
public class PigDisguise extends MobDisguise {
  public PigDisguise() { super(DisguiseType.PIG); }
  public PigDisguise(boolean baby) { super(DisguiseType.PIG); }
  public PigDisguise(boolean baby, boolean saddled) { super(DisguiseType.PIG); }
  public PigDisguise setSaddled(boolean b) { return this; }
}
