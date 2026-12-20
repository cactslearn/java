import java.util.Scanner;

public class ConsoleIODemo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Eneter your name");
            String name = scanner.nextLine();
            System.out.println("Enter quantity: ");
            int qty = Integer.parseInt(scanner.nextLine());
            // qty = scanner.nextInt();
            System.out.println(name + ": " + qty);
        }
    }
}
