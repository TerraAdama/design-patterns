import java.util.Observer;

public interface Observable {

    void subscribe(IObserver observer);
    void unsubscribe(IObserver observer);
    void notifyObservers();
}
