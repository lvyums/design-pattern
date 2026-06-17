public class ConcreteStateA extends State {
    @Override
    public void handle(Context context) {
        System.out.println("当前状态: A，处理请求...");
        System.out.println("切换到状态B");
        context.setState(new ConcreteStateB());
    }
}
