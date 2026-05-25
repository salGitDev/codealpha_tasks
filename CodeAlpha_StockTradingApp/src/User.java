import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class User {

    private String name;
    private double balance;

    private Map<String, Integer> portfolio = new HashMap<>();

    private List<Transaction> history = new ArrayList<>();

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public Map<String, Integer> getPortfolio() {
        return portfolio;
    }

    public List<Transaction> getHistory() {
        return history;
    }

     public boolean buyStock(Stock stock, int quantity) {

        double totalCost = stock.getPrice() * quantity;

        if (balance >= totalCost) {

            balance -= totalCost;

            portfolio.put(
                    stock.getSymbol(),
                    portfolio.getOrDefault(stock.getSymbol(), 0)
                            + quantity
            );

            Transaction transaction = new Transaction(
                    "BUY",
                    stock.getSymbol(),
                    quantity,
                    stock.getPrice()
            );

            history.add(transaction);

            DatabaseManager.saveTransaction(transaction);

            return true;
        }

        return false;
    }

     public boolean sellStock(Stock stock, int quantity) {

        int owned = portfolio.getOrDefault(stock.getSymbol(), 0);

        if (owned >= quantity) {

            portfolio.put(stock.getSymbol(), owned - quantity);

            balance += stock.getPrice() * quantity;

            Transaction transaction = new Transaction(
                    "SELL",
                    stock.getSymbol(),
                    quantity,
                    stock.getPrice()
            );

            history.add(transaction);

            DatabaseManager.saveTransaction(transaction);

            return true;
        }

        return false;
    }
}