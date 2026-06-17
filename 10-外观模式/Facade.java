public class Facade {
    private SubSystemA a = new SubSystemA();
    private SubSystemB b = new SubSystemB();
    private SubSystemC c = new SubSystemC();

    public void unifiedMethod() {
        System.out.println("外观模式统一调用:");
        a.methodA();
        b.methodB();
        c.methodC();
    }
}
