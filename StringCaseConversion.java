@FunctionalInterface
interface StringProcessor {
    String process(String input);
}

public class StringCaseConversion {
    public static void main(String[] args) {
        String text = "Java Lambda Expressions";

        StringProcessor toUpperCase = input -> input.toUpperCase();
        StringProcessor toLowerCase = input -> input.toLowerCase();

        System.out.println("Original String : " + text);
        System.out.println("Uppercase       : " + toUpperCase.process(text));
        System.out.println("Lowercase       : " + toLowerCase.process(text));
    }
}
