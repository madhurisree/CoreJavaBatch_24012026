public class ClassLoderTest {
    public static void main(String[] args) {

        //Application class loader class loader
        System.out.println("ClassLoader of this class " +ClassLoderTest.class.getClassLoader());

        //Boot Strap  class loader
        System.out.println("String classloader " +String.class.getClassLoader());

        //Extention class loader
        System.out.println("Extention class loader " +java.util.ArrayList.class.getClassLoader());

        //Extention class loader renamed as platform class loader(from java 9+) jAVA SE features
        System.out.println("platform class loader "+java.sql.Driver.class.getClassLoader());




    }
}
