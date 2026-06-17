public class Client {
    public static void main(String[] args) {
        System.out.println("=== 具体类A（钩子关闭）===");
        AbstractClass classA = new ConcreteClassA();
        classA.templateMethod();

        System.out.println("=== 具体类B（钩子开启）===");
        AbstractClass classB = new ConcreteClassB();
        classB.templateMethod();
    }
}
