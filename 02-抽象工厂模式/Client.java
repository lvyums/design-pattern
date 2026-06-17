public class Client {
    public static void main(String[] args) {
        System.out.println("=== 工厂A：苹果+白菜 ===");
        FruitAndVegetablesFactory factoryA = new AFactory();
        Fruit fruitA = factoryA.createFruit();
        Vegetables vegA = factoryA.createVegetables();
        fruitA.eat();
        vegA.show();

        System.out.println("\n=== 工厂B：香蕉+番茄 ===");
        FruitAndVegetablesFactory factoryB = new BFactory();
        Fruit fruitB = factoryB.createFruit();
        Vegetables vegB = factoryB.createVegetables();
        fruitB.eat();
        vegB.show();
    }
}
