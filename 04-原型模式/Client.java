public class Client {
    public static void main(String[] args) {
        System.out.println("=== 基础原型模式 ===");
        Prototype prototypeA = new ConcretePrototypeA();
        Prototype copyA = prototypeA.clone();

        Prototype prototypeB = new ConcretePrototypeB();
        Prototype copyB = prototypeB.clone();

        System.out.println("\n=== 带管理器的原型模式 ===");
        PrototypeManager manager = new PrototypeManager();
        manager.add("A", new ConcretePrototypeA());
        manager.add("B", new ConcretePrototypeB());

        Prototype fromManagerA = manager.get("A");
        Prototype fromManagerB = manager.get("B");
    }
}
