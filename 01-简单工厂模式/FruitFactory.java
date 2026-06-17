public class FruitFactory {
    public static Fruit createFruit(String type) {
        if ("apple".equals(type)) {
            return new Apple();
        } else if ("banana".equals(type)) {
            return new Banana();
        } else {
            throw new IllegalArgumentException("未知水果类型: " + type);
        }
    }
}
