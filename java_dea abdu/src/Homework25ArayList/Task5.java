package Homework25ArayList;
import java.util.ArrayList;
import java.util.List;
public class Task5 {
    public static void main(String[] args) {
        List<String> products = new ArrayList<>(
                List.of("Milk", "Bread", "Eggs")
        );

        products.addAll(List.of("Cheese", "Butter"));
        products.remove("Bread");
        System.out.println( products.contains("Milk"));
        for (String product : products) {
            System.out.println(product);
        }
        System.out.println( products.isEmpty());
    }
}
