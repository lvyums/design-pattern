public class Client {
    public static void main(String[] args) {
        ConcreteSubject subject = new ConcreteSubject();

        Observer observerA = new ConcreteObserverA();
        Observer observerB = new ConcreteObserverB();

        subject.attach(observerA);
        subject.attach(observerB);

        System.out.println("=== 设置状态为 Online ===");
        subject.setState("Online");

        System.out.println("\n=== 移除观察者A，设置状态为 Offline ===");
        subject.detach(observerA);
        subject.setState("Offline");
    }
}
