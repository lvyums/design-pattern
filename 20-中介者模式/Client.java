public class Client {
    public static void main(String[] args) {
        ConcreteMediator mediator = new ConcreteMediator();

        ConcreteColleagueA colleagueA = new ConcreteColleagueA(mediator);
        ConcreteColleagueB colleagueB = new ConcreteColleagueB(mediator);

        mediator.setColleagueA(colleagueA);
        mediator.setColleagueB(colleagueB);

        System.out.println("=== 同事A触发变更 ===");
        colleagueA.doSomething();

        System.out.println("\n=== 同事B触发变更 ===");
        colleagueB.doSomething();
    }
}
