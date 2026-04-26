package lab3.level1;
import java.util.*;

public class BinaryTree {
    public Node root;

    public void insert(Student data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node root, Student data) {
        if (root == null) return new Node(data);
        if (data.studentId < root.data.studentId) root.left = insertRec(root.left, data);
        else if (data.studentId > root.data.studentId) root.right = insertRec(root.right, data);
        return root;
    }

    public void printBreadthFirst() {
        if (root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("| Прізвище     | Ім'я       | Курс | Квиток   | Стать  | Місто        |");
        System.out.println("--------------------------------------------------------------------------");
        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            temp.data.printRow();
            if (temp.left != null) queue.add(temp.left);
            if (temp.right != null) queue.add(temp.right);
        }
        System.out.println("--------------------------------------------------------------------------");
    }
}