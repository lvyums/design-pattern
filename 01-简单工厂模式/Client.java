public class Client {
    public static void main(String[] args) {
        Fruit apple = FruitFactory.createFruit("apple");
        apple.eat();

        Fruit banana = FruitFactory.createFruit("banana");
        banana.eat();
    }
}
