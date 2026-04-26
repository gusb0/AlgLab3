package lab3.level3;

public class Student {
    public String lastName, firstName, gender, residence;
    public int course, studentId;

    public Student(String lastName, String firstName, int course, int studentId, String gender, String residence) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.course = course;
        this.studentId = studentId;
        this.gender = gender;
        this.residence = residence;
    }

    public void printRow() {
        System.out.printf("| %-12s | %-10s | %-4d | %-8d | %-6s | %-12s |\n",
                lastName, firstName, course, studentId, gender, residence);
    }
}