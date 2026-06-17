public class Client {
    public static void main(String[] args) {
        Context context = new Context(new ConcreteStrategyA());
        System.out.println("使用策略A:");
        context.executeStrategy();

        System.out.println("\n切换到策略B:");
        context.setStrategy(new ConcreteStrategyB());
        context.executeStrategy();

        System.out.println("\n切换到策略C:");
        context.setStrategy(new ConcreteStrategyC());
        context.executeStrategy();
    }
}
