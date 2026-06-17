public class AFactory implements FruitAndVegetablesFactory {
    @Override
    public Fruit createFruit() {
        return new Apple();
    }

    @Override
    public Vegetables createVegetables() {
        return new Cabbage();
    }
}
