public class ConcreteHandlerB extends Handler {
    @Override
    protected boolean canHandle(int level) {
        return level <= 2;
    }

    @Override
    protected void process(int level) {
        System.out.println("处理者B处理了级别 " + level + " 的请求");
    }
}
