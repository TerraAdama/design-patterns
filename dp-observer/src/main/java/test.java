public class test {
    public static void main(String[] args) {
        ObservableImpl observable = new ObservableImpl();
        IObserver observer1 = new ObserverImpl1() ;
        IObserver observer2 = new ObserverImpl2() ;
        observable.subscribe(observer1);
        observable.subscribe(observer2);
        observable.setState(29);
    }
}
