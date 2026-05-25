import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class DatabaseManager {

    public static void initializeDatabase() {

        String transactionTable = """
                CREATE TABLE IF NOT EXISTS transactions (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    type TEXT,
                    symbol TEXT,
                    quantity INTEGER,
                    price REAL,
                    date TEXT
                )
                """;

        try (
                Connection conn = DBConnection.connect();
                Statement stmt = conn.createStatement()
        ) {
            stmt.execute(transactionTable);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveTransaction(Transaction t) {

        String sql = "INSERT INTO transactions(type, symbol, quantity, price, date) VALUES(?,?,?,?,?)";

        try (
                Connection conn = DBConnection.connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, t.getType());
            ps.setString(2, t.getStockSymbol());
            ps.setInt(3, t.getQuantity());
            ps.setDouble(4, t.getPrice());
            ps.setString(5, t.getDate().toString());

            ps.executeUpdate();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}