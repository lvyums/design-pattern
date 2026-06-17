public class Client {
    public static void main(String[] args) {
        FlyweightFactory factory = new FlyweightFactory();

        Flyweight f1 = factory.getFlyweight("A");
        f1.operation("外部状态1");

        Flyweight f2 = factory.getFlyweight("A");
        f2.operation("外部状态2");

        Flyweight f3 = factory.getFlyweight("B");
        f3.operation("外部状态3");

        System.out.println("享元池大小: " + factory.getSize());
    }
}
