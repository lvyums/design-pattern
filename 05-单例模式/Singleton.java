public class Singleton {
    private static volatile Singleton instance;

    private Singleton() {
        System.out.println("创建单例实例");
    }

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("我是单例实例: " + this.hashCode());
    }
}
