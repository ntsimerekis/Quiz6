import java.util.ArrayList;
import java.util.List;

public class Stock {

    private String symbol;

    private double price;

    private List<Observer> observers = new ArrayList<>();

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void setPrice(double price) {
        this.price = price;
        observers.forEach(o -> o.update(symbol, price));
    }
}
