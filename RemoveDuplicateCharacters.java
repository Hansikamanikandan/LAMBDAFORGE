import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Function;

public class RemoveDuplicateCharacters {
    public static void main(String[] args) {
        String text = "programming";

        Function<String, String> removeDuplicates = input -> {
            Set<Character> uniqueCharacters = new LinkedHashSet<>();

            for (char character : input.toCharArray()) {
                uniqueCharacters.add(character);
            }

            StringBuilder result = new StringBuilder();
            for (char character : uniqueCharacters) {
                result.append(character);
            }

            return result.toString();
        };

        System.out.println("Original String : " + text);
        System.out.println("After Removing Duplicates: " + removeDuplicates.apply(text));
    }
}
