public class ConcreteElementB extends Element {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public String operationB() {
        return "元素B的操作";
    }
}
