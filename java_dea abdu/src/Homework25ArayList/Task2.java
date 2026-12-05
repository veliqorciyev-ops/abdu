package Homework25ArayList;
import java.util.ArrayList;
import java.util.List;
public class Task2 {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>(
                List.of("Alex", "Steve", "Anna", "Bob")
        );
        students.set(1, "John");
        students.add(0, "David");
        students.remove("Bob");
        for (String student : students) {
            System.out.println(student);
        }
    }
}
