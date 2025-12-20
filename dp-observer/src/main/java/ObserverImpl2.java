public class ObserverImpl2 implements IObserver {

    @Override
    public void update(int state) {
        System.out.println("============== State changed ==============");
        System.out.println("ObserverImpl1 state: " + Math.sqrt(state));
        System.out.println("============== State changed =============");
    }
}
