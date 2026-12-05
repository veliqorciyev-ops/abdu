package Homework25ArayList;
import java.util.ArrayList;
import java.util.List;
public class Task1 {
    public static void main(String[] args) {
        List<String> games = new ArrayList<>();
        games.add("Efootball");
        games.add("Fifa");
        games.add("UFC 5");
        games.add("Minecrafy");
        games.add("Gta Sanandreas");
        System.out.println(games);
        games.add(2, "Horza Forizon");
        System.out.println(games.size());
        System.out.println(games.get(2));
    }
}
