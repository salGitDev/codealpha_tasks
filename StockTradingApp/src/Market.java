import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Market {

    private List<Stock> stocks = new ArrayList<>();

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public List<Stock> getStocks() {
        return stocks;
    }

    public Stock getStock(String symbol) {

        for (Stock stock : stocks) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }

    public void simulateMarketChange() {

        Random random = new Random();

        for (Stock stock : stocks) {
            double change = -5 + (10 * random.nextDouble());
            stock.updatePrice(change);
        }
    }
}