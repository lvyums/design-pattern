public class ConcreteStateB extends State {
    @Override
    public void handle(Context context) {
        System.out.println("当前状态: B，处理请求...");
        System.out.println("切换到状态A");
        context.setState(new ConcreteStateA());
    }
}
