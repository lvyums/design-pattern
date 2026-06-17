public class ConcretePrototypeB implements Prototype {
    @Override
    public Prototype clone() {
        System.out.println("克隆 ConcretePrototypeB");
        return new ConcretePrototypeB();
    }
}
