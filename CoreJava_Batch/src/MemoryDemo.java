public class MemoryDemo {

    static int staticValue = 100;   // (1)

    int instanceValue = 200;        // (2)

    public static void main(String[] args) {   // (3)

        int localValue = 300;       // (4)

        MemoryDemo obj = new MemoryDemo(); // (5)

        obj.display(localValue);    // (6)
    }

    public void display(int paramValue) {  // (7)
        int localDisplay = 400;      // (8)
        System.out.println(paramValue + localDisplay);
    }
}
