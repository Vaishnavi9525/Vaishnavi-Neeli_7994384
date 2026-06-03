import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class LambdaExpression {
    public static void main(String[] args) {

        // Create list of strings
        List<String> names = new ArrayList<>();

        names.add("Karthik");
        names.add("Rahul");
        names.add("Sneha");
        names.add("Anjali");
        names.add("Vikram");

        // Sort list using lambda expression
        Collections.sort(names, (a, b) -> a.compareTo(b));

        // Display sorted list
        System.out.println("Sorted List:");

        for (String name : names) {
            System.out.println(name);
        }
    }
}
