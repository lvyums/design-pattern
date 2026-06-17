public class ConcreteClassB extends AbstractClass {
    @Override
    protected void step1() {
        System.out.println("具体类B: 执行步骤1");
    }

    @Override
    protected void step2() {
        System.out.println("具体类B: 执行步骤2");
    }

    @Override
    protected boolean hook() {
        return true;
    }
}
