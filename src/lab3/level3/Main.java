package lab3.level3;

public class Main {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // Додаємо дані так, щоб перевірити видалення
        tree.insert(new Student("Коваль", "Олена", 5, 300, "Жін", "Київ"));    // Видалиться
        tree.insert(new Student("Мельник", "Іван", 2, 100, "Чол", "Львів"));
        tree.insert(new Student("Біла", "Марія", 5, 500, "Жін", "Київ"));     // Видалиться
        tree.insert(new Student("Павленко", "Олег", 4, 400, "Чол", "Київ"));

        System.out.println("Дерево до видалення:");
        tree.printBreadthFirst();

        System.out.println("\nВидалення за критерієм (5 курс, Жін, Київ)...");
        tree.deleteByCriteria();

        System.out.println("\nДерево після видалення:");
        tree.printBreadthFirst();
    }
}