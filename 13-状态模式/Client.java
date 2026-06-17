public class Client {
    public static void main(String[] args) {
        Context context = new Context(new ConcreteStateA());

        System.out.println("=== 第一次请求 ===");
        context.request();

        System.out.println("\n=== 第二次请求 ===");
        context.request();

        System.out.println("\n=== 第三次请求 ===");
        context.request();
    }
}
