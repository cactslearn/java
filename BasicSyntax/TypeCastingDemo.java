public class TypeCastingDemo {
    public static void main(String[] args) {
        int wholeNumber = 42;
        double decimalNumber = wholeNumber;
        long bigNumber = wholeNumber;

        System.out.println(decimalNumber);
        System.out.println(bigNumber);

        double price = 19.99;
        int roundPrice = (int) price;

        int largeInt = 130;
        byte smallByte = (byte) largeInt;
        System.out.println(roundPrice);
        System.out.println(smallByte);

        byte a = 10;
        byte b = 20;
        double sum = a + b;
        System.out.println(sum);
    }
}
