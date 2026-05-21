# TASK 2: Stock Trading Platform

## Repository Name
`StockTradingApp`

## Student Name
Ibrahim Salieu Kamara 🌍

---

# Table of Contents

1. Problem
2. System Design
3. Architecture
4. Directory Structure
5. Main.java
6. Stock.java
7. Market.java
8. Transaction.java
9. Conclusion

---

# Problem

• Stock trading simulation:  
Need a platform to mimic basic buy and sell operations in a stock market.

• Data management:  
Must handle buyers and sellers information efficiently using OOP principles.

• Persistence:  
Store and retrieve portfolio data when needed, optionally using file I/O or a database.

• Performance tracking:  
Allow users to monitor their portfolio holdings, balance updates, and transaction history over time.

---

# System Design

## User Interface

Landing page shows project title, logo, and user’s current balance.

• Left table: available market stocks.  
• Right table: user portfolio holdings.

• Buttons:
- Buy (green)
- Sell (light blue)
- Refresh (mild red/warning)

---

# Architecture

• Object-oriented design using dedicated classes:
- Main
- Market
- Stock
- Transaction
- User
- DBConnection
- DatabaseManager
- MainFrame

• Encapsulation applied to stock information, user portfolio management, and transaction handling.

• SQLite database integration implemented for transaction persistence and data management.

---

# Directory Structure

```text
StockTradingApp/
│
├── database/
│     stockapp.db
│
├── lib/
│     sqlite-jdbc-3.53.1.0.jar
│
├── src/
│     Main.java
│     MainFrame.java
│     Market.java
│     Stock.java
│     Transaction.java
│     User.java
│     DBConnection.java
│     DatabaseManager.java
│
├── sqlite/
│     sqlite3.exe
│     sqldiff.exe
│     sqlite3_analyzer.exe
│     sqlite3_rsync.exe
```

---

# Main.java

```java
public class Main {

    public static void main(String[] args) {

        DatabaseManager.initializeDatabase();

        Market market = new Market();

        market.addStock(new Stock(
                "AAPL",
                "Apple",
                150.00
        ));

        market.addStock(new Stock(
                "TSLA",
                "Tesla",
                250.00
        ));

        market.addStock(new Stock(
                "GOOG",
                "Google",
                2800.00
        ));

        User user = new User(
                "Ibrahim Salieu Kamara",
                10000
        );

        new MainFrame(user, market);
    }
}
```

---

# Stock.java

```java
public class Stock {

    private String symbol;
    private String name;
    private double price;

    public Stock(
            String symbol,
            String name,
            double price
    ) {

        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void updatePrice(double changePercent) {

        price += price * changePercent / 100;
    }
}
```

---

# Market.java

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Market {

    private List<Stock> stocks =
            new ArrayList<>();

    public void addStock(Stock stock) {

        stocks.add(stock);
    }

    public List<Stock> getStocks() {

        return stocks;
    }

    public Stock getStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol()
                    .equalsIgnoreCase(symbol)) {

                return stock;
            }
        }

        return null;
    }

    public void simulateMarketChange() {

        Random random = new Random();

        for (Stock stock : stocks) {

            double change =
                    -5 + (10 * random.nextDouble());

            stock.updatePrice(change);
        }
    }
}
```

---

# Transaction.java

```java
public class Transaction {

    private String type;
    private String symbol;
    private int quantity;
    private double price;

    public Transaction(
            String type,
            String symbol,
            int quantity,
            double price
    ) {

        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}
```

---

# Conclusion

The Stock Trading Platform successfully demonstrates
how Java can be used to simulate stock market operations
using Object-Oriented Programming principles.

The project integrates:
- Java Swing GUI development
- SQLite database persistence
- Real-time stock price simulation
- Portfolio tracking
- Transaction management

The application also highlights modular software design,
clean UI implementation, database integration,
and structured backend architecture using Java.