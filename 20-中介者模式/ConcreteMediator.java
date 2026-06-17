public class ConcreteMediator extends Mediator {
    private ConcreteColleagueA colleagueA;
    private ConcreteColleagueB colleagueB;

    public void setColleagueA(ConcreteColleagueA colleagueA) {
        this.colleagueA = colleagueA;
    }

    public void setColleagueB(ConcreteColleagueB colleagueB) {
        this.colleagueB = colleagueB;
    }

    @Override
    public void colleagueChanged(Colleague colleague) {
        if (colleague == colleagueA) {
            System.out.println("中介者: 收到同事A的变更，通知同事B");
            colleagueB.action();
        } else if (colleague == colleagueB) {
            System.out.println("中介者: 收到同事B的变更，通知同事A");
            colleagueA.action();
        }
    }
}
