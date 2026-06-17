public class Context {
    private State state;

    public Context(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
        System.out.println("状态变更为: " + state.getClass().getSimpleName());
    }

    public void request() {
        state.handle(this);
    }
}
