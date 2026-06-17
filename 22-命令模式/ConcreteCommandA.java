public class ConcreteCommandA implements Command {
    private Receiver receiver;

    public ConcreteCommandA(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        System.out.println("命令A执行:");
        receiver.action();
    }

    @Override
    public void undo() {
        System.out.println("命令A撤销:");
        receiver.undoAction();
    }
}
