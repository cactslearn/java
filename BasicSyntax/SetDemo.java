import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {
    public static void main(String[] args) {
        Set<String> tags = new HashSet<>();
        tags.add("java");
        tags.add("stream");
        boolean addedeDuplicate = tags.add("java");

        System.out.println(addedeDuplicate);
        System.out.println(tags.contains("stream"));
        System.out.println(tags);

        Set<String> setA = new HashSet<>(Set.of("read", "write", "execute"));
        Set<String> setB = new HashSet<>(Set.of("write", "delete"));

        Set<String> union = new HashSet<>(setA);
        union.addAll(setB);

        Set<String> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);

        Set<String> difference = new HashSet<>(setB);
        difference.removeAll(setA);

        System.out.println(union);
        System.out.println(intersection);
        System.out.println(difference);

        Set<String> insertOrder = new LinkedHashSet<>(Set.of("b", "a", "c"));
        Set<String> sortedOrder = new TreeSet<>(Set.of("b", "a", "c"));
        System.out.println(insertOrder);
        System.out.println(sortedOrder);
    }
}
