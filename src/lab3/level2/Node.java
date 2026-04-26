package lab3.level2;

public class Node {
    public Student data;
    public Node left, right;

    public Node(Student data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}