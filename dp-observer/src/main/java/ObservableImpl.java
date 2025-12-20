import java.util.ArrayList;
import java.util.List;

public class ObservableImpl implements Observable {

    private int state;
    private List<IObserver> observers = new ArrayList<IObserver>();
    @Override
    public void subscribe(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (IObserver observer : observers) {
            observer.update(state);
        }
    }

    public void setState(int state) {
        this.state = state;
        notifyObservers();
    }
}
