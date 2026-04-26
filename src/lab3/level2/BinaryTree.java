package lab3.level2;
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
        printHeader();
        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            temp.data.printRow();
            if (temp.left != null) queue.add(temp.left);
            if (temp.right != null) queue.add(temp.right);
        }
        System.out.println("--------------------------------------------------------------------------");
    }

    public void searchByCriteria() {
        System.out.println("\nРЕЗУЛЬТАТ ПОШУКУ (5 курс, Жін, Київ):");
        if (root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        boolean found = false;
        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            Student s = temp.data;
            if (s.course == 5 && s.gender.equalsIgnoreCase("Жін") && s.residence.equalsIgnoreCase("Київ")) {
                if (!found) printHeader();
                s.printRow();
                found = true;
            }
            if (temp.left != null) queue.add(temp.left);
            if (temp.right != null) queue.add(temp.right);
        }
        if (!found) System.out.println("Студентів не знайдено.");
        else System.out.println("--------------------------------------------------------------------------");
    }

    private void printHeader() {
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("| Прізвище     | Ім'я       | Курс | Квиток   | Стать  | Місто        |");
        System.out.println("--------------------------------------------------------------------------");
    }
}