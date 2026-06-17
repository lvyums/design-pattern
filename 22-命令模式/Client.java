public class Client {
    public static void main(String[] args) {
        Receiver receiver = new Receiver();
        Invoker invoker = new Invoker();

        Command commandA = new ConcreteCommandA(receiver);
        Command commandB = new ConcreteCommandB(receiver);

        System.out.println("=== 执行命令A ===");
        invoker.executeCommand(commandA);

        System.out.println("\n=== 执行命令B ===");
        invoker.executeCommand(commandB);

        System.out.println("\n=== 撤销命令B ===");
        invoker.undoLastCommand();

        System.out.println("\n=== 撤销命令A ===");
        invoker.undoLastCommand();
    }
}
