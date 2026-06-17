public class Originator {
    private String state;

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
        System.out.println("当前状态: " + state);
    }

    public Memento createMemento() {
        System.out.println("保存状态: " + state);
        return new Memento(state);
    }

    public void restore(Memento memento) {
        state = memento.getState();
        System.out.println("恢复状态: " + state);
    }
}
