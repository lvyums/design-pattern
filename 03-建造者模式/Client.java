public class Client {
    public static void main(String[] args) {
        KFCWaiter waiter = new KFCWaiter();

        MealBuilder builderA = new SubMealBuilderA();
        waiter.setMealBuilder(builderA);
        Meal mealA = waiter.construct();
        System.out.println("套餐A：" + mealA.getFood() + " + " + mealA.getDrink());

        MealBuilder builderB = new SubMealBuilderB();
        waiter.setMealBuilder(builderB);
        Meal mealB = waiter.construct();
        System.out.println("套餐B：" + mealB.getFood() + " + " + mealB.getDrink());
    }
}
