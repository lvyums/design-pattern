public class Client {
    public static void main(String[] args) {
        ObjectStructure structure = new ObjectStructure();
        structure.add(new ConcreteElementA());
        structure.add(new ConcreteElementB());
        structure.add(new ConcreteElementA());

        Visitor visitor = new Visitor() {
            @Override
            public void visit(ConcreteElementA element) {
                System.out.println("访问 " + element.operationA());
            }

            @Override
            public void visit(ConcreteElementB element) {
                System.out.println("访问 " + element.operationB());
            }
        };

        System.out.println("访问者遍历所有元素:");
        structure.accept(visitor);
    }
}
