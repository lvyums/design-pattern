public class Client {
    public static void main(String[] args) {
        Handler handlerA = new ConcreteHandlerA();
        Handler handlerB = new ConcreteHandlerB();
        Handler handlerC = new ConcreteHandlerC();

        handlerA.setNext(handlerB);
        handlerB.setNext(handlerC);

        System.out.println("=== 级别1的请求 ===");
        handlerA.handleRequest(1);

        System.out.println("\n=== 级别2的请求 ===");
        handlerA.handleRequest(2);

        System.out.println("\n=== 级别3的请求 ===");
        handlerA.handleRequest(3);

        System.out.println("\n=== 级别4的请求 ===");
        handlerA.handleRequest(4);
    }
}
