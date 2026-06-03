import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class StreamApi {
    public static void main(String[] args) {

        // Create list of integers
        List<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(15);
        numbers.add(22);
        numbers.add(33);
        numbers.add(40);
        numbers.add(55);
        numbers.add(68);

        // Filter even numbers using Stream API
        List<Integer> evenNumbers = numbers.stream()
                                           .filter(num -> num % 2 == 0)
                                           .collect(Collectors.toList());

        // Display result
        System.out.println("Even Numbers:");

        for (int num : evenNumbers) {
            System.out.println(num);
        }
    }
}

