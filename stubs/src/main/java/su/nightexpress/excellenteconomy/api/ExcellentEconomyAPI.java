package su.nightexpress.excellenteconomy.api;
import su.nightexpress.excellenteconomy.api.currency.ExcellentCurrency;
import org.bukkit.OfflinePlayer;
public class ExcellentEconomyAPI {
  public static ExcellentEconomyAPI getInstance() { return null; }
  public double getBalance(OfflinePlayer p, ExcellentCurrency c) { return 0d; }
  public void deposit(OfflinePlayer p, ExcellentCurrency c, double a) {}
  public void withdraw(OfflinePlayer p, ExcellentCurrency c, double a) {}
  public void setBalance(OfflinePlayer p, ExcellentCurrency c, double a) {}
  public ExcellentCurrency getCurrency(String id) { return null; }
}
