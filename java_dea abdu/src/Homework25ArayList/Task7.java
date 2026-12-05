package Homework25ArayList;
import java.util.ArrayList;
import java.util.List;
public class Task7 {
    public static void main(String[] args) {
        List<String> players = new ArrayList<>(
                List.of("Steve", "Alex", "Bob", "Anna", "Steve")
        );
        players.add(2, "John");
        int bobIndex = players.indexOf("Bob");
        if (bobIndex != -1) {
            players.set(bobIndex, "David");
        }
        players.remove("Steve");
        System.out.println( players.lastIndexOf("Steve"));
        for (int i = 0; i < players.size(); i++) {
            System.out.println(i + " — " + players.get(i));
        }
        System.out.println( players.size());
    }
}
