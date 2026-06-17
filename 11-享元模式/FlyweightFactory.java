import java.util.HashMap;
import java.util.Map;

public class FlyweightFactory {
    private Map<String, Flyweight> pool = new HashMap<>();

    public Flyweight getFlyweight(String key) {
        if (!pool.containsKey(key)) {
            System.out.println("创建新的享元对象: " + key);
            pool.put(key, new ConcreteFlyweight(key));
        } else {
            System.out.println("复用已有享元对象: " + key);
        }
        return pool.get(key);
    }

    public int getSize() {
        return pool.size();
    }
}
