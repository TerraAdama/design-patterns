import java.util.Observable;
import java.util.Observer;

public class ObserverImpl1 implements IObserver {
    @Override
    public void update(int state) {
        System.out.println("============== State changed ==============");
        System.out.println("ObserverImpl1 state: " + Math.cos(state));
        System.out.println("============== State changed =============");
    }
}
