public class HelloApp {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder();

        if (args.length == 0) {
            sb.append("World");
        } else {
            boolean first = true;

            for (String name : args) {
                if (!first) {
                    sb.append(", ");
                }
                sb.append(name);
                first = false;
            }
        }

        System.out.println("Hello, " + sb.toString() + "!");
    }
}