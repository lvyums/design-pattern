public class ConcreteCommandB implements Command {
    private Receiver receiver;

    public ConcreteCommandB(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        System.out.println("命令B执行:");
        receiver.action();
    }

    @Override
    public void undo() {
        System.out.println("命令B撤销:");
        receiver.undoAction();
    }
}
