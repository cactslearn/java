import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Comparator;
import java.util.List;

public class LambdaExpressions {

    @FunctionalInterface
    interface PriceFormatter {
        String format(double amount);
    }

    public static void main(String[] args) {
        List<String> items = List.of("Mouse", "Keyboard", "USB hub", "Monitor");

        Predicate<String> hasLongName = name -> name.length() > 3;

        Function<String, Integer> nameLength = name -> {
            return name.trim().length();
        };

        List<String> filteredSorted = items.stream()
                .filter(hasLongName)
                .sorted(Comparator.comparingInt(name -> name.length()))
                .toList();

        PriceFormatter inrFormatter = amount -> "INR " + String.format("%.2f", amount);

        System.out.println("Filtered & Sorted: " + filteredSorted);
        System.out.println("length of 'Mouse': " + nameLength.apply("Mouse"));
        System.out.println("Formatted price: " + inrFormatter.format(1499.5));
    }
}
