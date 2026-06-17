public abstract class Handler {
    private Handler next;

    public void setNext(Handler next) {
        this.next = next;
    }

    public Handler getNext() {
        return next;
    }

    public void handleRequest(int level) {
        if (canHandle(level)) {
            process(level);
        } else if (next != null) {
            System.out.println(getClass().getSimpleName() + " 无法处理，传递给下一个处理者");
            next.handleRequest(level);
        } else {
            System.out.println("没有处理者能处理该请求");
        }
    }

    protected abstract boolean canHandle(int level);
    protected abstract void process(int level);
}
