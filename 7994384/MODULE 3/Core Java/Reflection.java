import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

// Target class
class Student {

    // Method 1
    public void display() {
        System.out.println("Student display method called");
    }

    // Method 2
    public int add(int a, int b) {
        return a + b;
    }
}

class Reflection {
    public static void main(String[] args) {

        try {

            // Load class dynamically
            Class<?> cls = Class.forName("Student");

            System.out.println("Class Name: " + cls.getName());

            // Get all declared methods
            Method[] methods = cls.getDeclaredMethods();

            System.out.println("\nMethods in Class:");

            // Print method names and parameters
            for (Method method : methods) {

                System.out.println("Method Name: " + method.getName());

                Parameter[] params = method.getParameters();

                System.out.print("Parameters: ");

                if (params.length == 0) {
                    System.out.print("No Parameters");
                } else {

                    for (Parameter p : params) {
                        System.out.print(p.getType().getSimpleName() + " ");
                    }
                }

                System.out.println("\n");
            }

            // Create object dynamically
            Object obj = cls.getDeclaredConstructor().newInstance();

            // Invoke display() method
            Method displayMethod = cls.getDeclaredMethod("display");

            displayMethod.invoke(obj);

            // Invoke add() method
            Method addMethod =
                    cls.getDeclaredMethod("add", int.class, int.class);

            Object result = addMethod.invoke(obj, 10, 20);

            System.out.println("\nResult from add(): " + result);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
