public class ConcreteDecoratorA extends Decorator {
    public ConcreteDecoratorA(Component component) {
        super(component);
    }

    @Override
    public void operation() {
        System.out.println("装饰者A - 前置增强");
        super.operation();
        System.out.println("装饰者A - 后置增强");
    }
}
