package Homework25ArayList;
import java.util.ArrayList;
import java.util.List;
public class Task6 {
    public static void main(String[] args) {
        List<String> letters = new ArrayList<>(
                List.of("A", "B", "C", "D", "E", "F")
        );
        List<String> sub = letters.subList(1, 4);
        System.out.println( sub);
        sub.set(0, "X");
        System.out.println( letters);
    }
}
