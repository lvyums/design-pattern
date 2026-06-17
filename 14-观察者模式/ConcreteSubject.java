public class ConcreteSubject extends Subject {
    private String state;

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
        System.out.println("主题状态变更为: " + state);
        notifyObservers(state);
    }
}
