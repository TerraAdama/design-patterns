public class Context {
    private IStrategy strategy = new DefaultStrategyImpl();
    public void applyStrategy() {
        System.out.println("***************************");
        System.out.println("Application de la strategie");
        strategy.applyStrategy();
        System.out.println("***************************");
    }

    public void setStrategy(IStrategy strategy) {
        this.strategy = strategy;
    }
}
