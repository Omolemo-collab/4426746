
public class main {
    public static void main(String[] args) {
        BinaryTree<Integer>bt1 = new BinaryTree<>();
        BinaryTree<Integer> bt2 = new BinaryTree<>();

        int[] values = {56, 23, 34, 45, 27};

        for (int value : values) {
            bt1.insert(value);
            bt2.insert(value);
        } 
    }
}