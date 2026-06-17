public class ConcreteHandlerC extends Handler {
    @Override
    protected boolean canHandle(int level) {
        return level <= 3;
    }

    @Override
    protected void process(int level) {
        System.out.println("处理者C处理了级别 " + level + " 的请求");
    }
}
