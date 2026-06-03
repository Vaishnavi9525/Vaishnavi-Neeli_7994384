import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Record definition
record Person(String name, int age) {
}

class Record {
    public static void main(String[] args) {

        // Create record objects
        Person p1 = new Person("Karthik", 21);
        Person p2 = new Person("Rahul", 17);
        Person p3 = new Person("Sneha", 24);

        // Print record objects
        System.out.println("Person Details:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        // Store records in a list
        List<Person> people = new ArrayList<>();

        people.add(p1);
        people.add(p2);
        people.add(p3);

        // Filter persons with age >= 18
        List<Person> adults = people.stream()
                                    .filter(person -> person.age() >= 18)
                                    .collect(Collectors.toList());

        // Display filtered records
        System.out.println("\nAdults:");

        for (Person person : adults) {
            System.out.println(person);
        }
    }
}