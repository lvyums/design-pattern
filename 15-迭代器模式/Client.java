public class Client {
    public static void main(String[] args) {
        ConcreteAggregate<String> aggregate = new ConcreteAggregate<>();
        aggregate.add("元素A");
        aggregate.add("元素B");
        aggregate.add("元素C");
        aggregate.add("元素D");

        System.out.println("遍历集合:");
        Iterator<String> iterator = aggregate.createIterator();
        while (iterator.hasNext()) {
            System.out.println("  -> " + iterator.next());
        }
    }
}
