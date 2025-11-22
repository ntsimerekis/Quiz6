import java.util.HashMap;
import java.util.Map;

public class ObserverImpl implements Observer {

    Map<String, Double> priceHistory = new HashMap<>();

    @Override
    public void update(String symbol, double price) {
        if (priceHistory.containsKey(symbol)) {
            double prevPrice = priceHistory.get(symbol);
            if (price > prevPrice) {
                System.out.println("Observer: " + symbol + " price went up from " + prevPrice + " to " + price);
            } else if (price < prevPrice) {
                System.out.println("Observer: " + symbol + " price went down from " + prevPrice + " to " + price);
            } else {
                System.out.println("Observer: " + symbol + " price remained the same from" + prevPrice + " to " + price);
            }

        } else {
            System.out.println("Observer: " + symbol + ": " + price + " is not in the history");
        }

        priceHistory.put(symbol, price);
    }
}
