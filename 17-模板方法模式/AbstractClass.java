public abstract class AbstractClass {
    public final void templateMethod() {
        step1();
        step2();
        if (hook()) {
            System.out.println("  [钩子] 额外处理已启用");
        }
        System.out.println("  模板方法完成\n");
    }

    protected abstract void step1();
    protected abstract void step2();

    protected boolean hook() {
        return false;
    }
}
