package BasicSyntax;

public class VariableScopeDemo {
    static int totalDemos = 0;

    String lable;
    int count;

    public VariableScopeDemo(String lable, int startCount) {
        this.lable = lable;
        this.count = startCount;
        totalDemos++;
    }

    public void runDemo(int step) {
        boolean isPositive = step > 0;
        if (isPositive) {
            int nextValue = count + step;
            System.out.println(this.lable + " -> nextvalue (blcok scope): " + nextValue);
        }

        System.out.println("Instancce count: " + count + ", Total demos: " + totalDemos);
    }

    public static void main(String[] args) {
        VariableScopeDemo demo = new VariableScopeDemo("Counter A", 10);
        demo.runDemo(5);
    }
}