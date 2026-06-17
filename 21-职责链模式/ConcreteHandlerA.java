public class ConcreteHandlerA extends Handler {
    @Override
    protected boolean canHandle(int level) {
        return level <= 1;
    }

    @Override
    protected void process(int level) {
        System.out.println("处理者A处理了级别 " + level + " 的请求");
    }
}
