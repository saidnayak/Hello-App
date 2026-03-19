public class HelloApp {
    public static void main(String[] args) {

        // Default value
        String name = "World";

        // Override if argument is given
        if (args.length > 0) {
            name = args[0];
        }

        System.out.println("Hello, " + name + "!");
    }
}