import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        DatabaseManager.initializeDatabase();

        Market market = new Market();

        market.addStock(new Stock("TSLA", "Tesla", 220));
        market.addStock(new Stock("AAPL", "Apple", 150));
        market.addStock(new Stock("MSFT", "Microsoft", 300));

        User user = new User("Ibrahim Salieu Kamara", 10000);

        SwingUtilities.invokeLater(() -> {
            new MainFrame(user, market);
        });
    }
}