public class ConcreteElementA extends Element {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public String operationA() {
        return "元素A的操作";
    }
}
