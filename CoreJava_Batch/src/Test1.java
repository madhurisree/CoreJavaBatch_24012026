class A {
    static {
        System.out.println("A class initialized");
    }
}
public class Test1{
    public static void main(String[] args) {
        A obj; // only reference
        System.out.println("Main executed");
    }

}
