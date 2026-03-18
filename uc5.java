public class Uc5 {
    public static void main(String[] args) {

        StringBuilder namesBuilder = new StringBuilder();

        // Check if no arguments are provided
        if (args.length == 0) {
            namesBuilder.append("World");
        } else {
            // Use enhanced for loop to iterate through arguments
            for (String name : args) {
                if (namesBuilder.length() > 0) {
                    namesBuilder.append(", ");
                }
                namesBuilder.append(name);
            }
        }

        // Final greeting
        System.out.println("Hello, " + namesBuilder.toString() + "!");
    }
}