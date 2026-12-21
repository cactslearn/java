import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MapDemo {
    static class BadKey {
        private final String name;

        BadKey(String name) {
            this.name = name;
        }

        @Override
        public int hashCode() {
            return 42;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o)
                return true;
            if (!(o instanceof BadKey other))
                return false;
            return Objects.equals(name, other.name);
        }
    }

    public static void main(String[] args) {
        Map<String, String> dictionary = new HashMap<>();
        dictionary.put("map", "A kind of collection");
        dictionary.put("key", "A unsique key in map associated with value to bstore or retive");
        dictionary.put("value", "The data stored and retrived using key");

        System.out.println(dictionary.get("key"));
        System.out.println(dictionary.getOrDefault("array", "Word not found"));

        dictionary.put("value", "New value for key");
        dictionary.remove("key");

        for (Map.Entry<String, String> entry : dictionary.entrySet()) {
            System.out.println((entry.getKey() + " -> " + entry.getValue()));
        }

        Map<BadKey, String> map = new HashMap<>();
        BadKey k1 = new BadKey("alpha");
        BadKey k2 = new BadKey("beta");

        map.put(k1, "First value");
        map.put(k2, "Second value");

        map.put(new BadKey("alpha"), "Updated first value");

        System.out.println(map.size());
        System.out.println("alpha -> " + map.get(new BadKey("alpha")));
        System.out.println("beta -> " + map.get(new BadKey("beta")));
    }
}
