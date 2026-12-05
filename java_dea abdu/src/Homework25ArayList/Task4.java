package Homework25ArayList;
import java.util.ArrayList;
import java.util.List;
public class Task4 {
    public static void main(String[] args) {
        List<Integer> scores = new ArrayList<>(
                List.of(70, 85, 90, 60, 100)
        );
        scores.set(3, 95);
        scores.add(80);
        scores.remove(Integer.valueOf(70));
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        System.out.println( sum);
    }
}
