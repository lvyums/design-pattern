public class Client {
    public static void main(String[] args) {
        Originator originator = new Originator();
        Caretaker caretaker = new Caretaker();

        originator.setState("状态1");
        caretaker.add(originator.createMemento());

        originator.setState("状态2");
        caretaker.add(originator.createMemento());

        originator.setState("状态3");
        System.out.println("\n当前状态: " + originator.getState());

        System.out.println("\n恢复到状态1:");
        originator.restore(caretaker.get(0));

        System.out.println("\n恢复到状态2:");
        originator.restore(caretaker.get(1));
    }
}
