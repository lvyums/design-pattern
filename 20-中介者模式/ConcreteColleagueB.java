public class ConcreteColleagueB extends Colleague {
    public ConcreteColleagueB(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void action() {
        System.out.println("同事B执行操作");
    }

    public void doSomething() {
        System.out.println("同事B触发变更");
        mediator.colleagueChanged(this);
    }
}
