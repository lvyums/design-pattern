public class Client {
    public static void main(String[] args) {
        Composite root = new Composite("根节点");
        Composite branch1 = new Composite("分支1");
        Composite branch2 = new Composite("分支2");

        Leaf leaf1 = new Leaf("叶子1");
        Leaf leaf2 = new Leaf("叶子2");
        Leaf leaf3 = new Leaf("叶子3");

        branch1.add(leaf1);
        branch1.add(leaf2);
        branch2.add(leaf3);

        root.add(branch1);
        root.add(branch2);

        root.operation();
    }
}
