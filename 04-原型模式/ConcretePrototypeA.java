public class ConcretePrototypeA implements Prototype {
    @Override
    public Prototype clone() {
        System.out.println("克隆 ConcretePrototypeA");
        return new ConcretePrototypeA();
    }
}
