public class ClaasLoaderDemo {

    public static void main(String[] args) {
        //Application class loader
        System.out.println("Class loader of this class "+ClaasLoaderDemo.class.getClassLoader());

        //Boot strap class loader
        System.out.println("Class loader of String class "+String.class.getClassLoader());

        //extention class loader
        System.out.println("Class loader of Arraylist class "+java.util.ArrayList.class.getClassLoader());

        //platform classloader
        System.out.println("Class loader of Arraylist class "+java.sql.Driver.class.getClassLoader());
    }
}
