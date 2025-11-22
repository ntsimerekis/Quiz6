import java.util.Random;

public class Main {
    public static void main(String[] args) {
        final Random rand = new Random();
        rand.setSeed(System.currentTimeMillis());

        final Observer observer = new ObserverImpl();

        final Stock rocketLab = new Stock("RKLB", 500.0);
        rocketLab.addObserver(observer);

        rocketLab.setPrice(rand.nextDouble(100));

        rocketLab.setPrice(rand.nextDouble(100));

        rocketLab.setPrice(rand.nextDouble(100));

        rocketLab.setPrice(rand.nextDouble(100));

        rocketLab.setPrice(rand.nextDouble(100));
    }
}