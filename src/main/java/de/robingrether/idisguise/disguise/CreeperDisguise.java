package de.robingrether.idisguise.disguise;
public class CreeperDisguise extends MobDisguise {
  public CreeperDisguise() { super(DisguiseType.CREEPER); }
  public CreeperDisguise(boolean powered) { super(DisguiseType.CREEPER); }
  public CreeperDisguise setPowered(boolean b) { return this; }
}
