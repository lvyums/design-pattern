public class BFactory implements FruitAndVegetablesFactory {
    @Override
    public Fruit createFruit() {
        return new Banana();
    }

    @Override
    public Vegetables createVegetables() {
        return new Tomato();
    }
}
