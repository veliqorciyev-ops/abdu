package Homework25ArayList;
import java.util.ArrayList;
import java.util.List;
public class Task3 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(
                List.of("Alex", "Bob", "Alex", "Steve", "Anna", "Alex")
        );
        System.out.println( names.indexOf("Alex"));
        System.out.println( names.lastIndexOf("Alex"));
        System.out.println( names.contains("Steve"));
        System.out.println( names.contains("David"));
        System.out.println( names.size());
    }
}
