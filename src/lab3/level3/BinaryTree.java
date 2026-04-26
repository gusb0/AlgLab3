package lab3.level3;
import java.util.*;

public class BinaryTree {
    public Node root;

    public void insert(Student data) { root = insertRec(root, data); }

    private Node insertRec(Node root, Student data) {
        if (root == null) return new Node(data);
        if (data.studentId < root.data.studentId) root.left = insertRec(root.left, data);
        else if (data.studentId > root.data.studentId) root.right = insertRec(root.right, data);
        return root;
    }

    // Метод видалення за критерієм Варіанту 9
    public void deleteByCriteria() {
        List<Integer> ids = new ArrayList<>();
        collectIds(root, ids);
        for (int id : ids) {
            root = deleteNode(root, id);
        }
    }

    private void collectIds(Node node, List<Integer> ids) {
        if (node == null) return;
        Student s = node.data;
        if (s.course == 5 && s.gender.equalsIgnoreCase("Жін") && s.residence.equalsIgnoreCase("Київ")) {
            ids.add(s.studentId);
        }
        collectIds(node.left, ids);
        collectIds(node.right, ids);
    }

    private Node deleteNode(Node root, int id) {
        if (root == null) return null;
        if (id < root.data.studentId) root.left = deleteNode(root.left, id);
        else if (id > root.data.studentId) root.right = deleteNode(root.right, id);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            root.data = findMin(root.right).data;
            root.right = deleteNode(root.right, root.data.studentId);
        }
        return root;
    }

    private Node findMin(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    public void printBreadthFirst() {
        if (root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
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