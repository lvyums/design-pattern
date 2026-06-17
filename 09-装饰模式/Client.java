public class Client {
    public static void main(String[] args) {
        Component component = new ConcreteComponent();
        System.out.println("=== 基础组件 ===");
        component.operation();

        System.out.println("\n=== 装饰者A包装 ===");
        Component decoratedA = new ConcreteDecoratorA(component);
        decoratedA.operation();

        System.out.println("\n=== 装饰者B再包装 ===");
        Component decoratedB = new ConcreteDecoratorB(decoratedA);
        decoratedB.operation();
    }
}
