package lab3.level3;

public class Node {
    public Student data;
    public Node left, right;

    public Node(Student data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}