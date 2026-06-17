public class ConcreteColleagueA extends Colleague {
    public ConcreteColleagueA(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void action() {
        System.out.println("同事A执行操作");
    }

    public void doSomething() {
        System.out.println("同事A触发变更");
        mediator.colleagueChanged(this);
    }
}
