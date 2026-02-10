/**
 * JVM Memory Storage Demonstration
 * This program shows where different Java elements are stored in JVM memory
 */

public class JVMMemoryDemo {
    
    // STORED IN: Heap Memory (Method Area/Metaspace in modern JVMs)
    // Static variables belong to the class, not instances
    private static int staticCounter = 100;
    
    // STORED IN: Heap Memory (Method Area/Metaspace)
    // Static final constants are also stored in Method Area
    private static final String COMPANY_NAME = "TechCorp";
    
    // STORED IN: Heap Memory (as part of object instance)
    // Instance variables are stored in heap as part of the object
    private int instanceId;
    private String instanceName;
    
    // STORED IN: Heap Memory (Method Area/Metaspace)
    // Method code itself is stored in Method Area
    public JVMMemoryDemo(int id, String name) {
        // STORED IN: Stack Memory (method parameter)
        // 'id' parameter is stored on the stack
        
        // STORED IN: Stack Memory (method parameter - reference)
        // 'name' parameter reference is on stack
        // Actual String object "Example" is in Heap (String Pool if literal)
        
        this.instanceId = id;      // 'this' reference points to Heap object
        this.instanceName = name;  // String reference stored in Heap as part of object
    }
    
    public static void main(String[] args) {
        // STORED IN: Stack Memory (local variable - reference)
        // 'args' is a reference to String array object in Heap
        
        System.out.println("=== JVM Memory Storage Demonstration ===\n");
        
        // STORED IN: Stack Memory (local variable - primitive)
        // Primitive variables in methods are stored on Stack
        int localPrimitive = 42;
        
        // STORED IN: Stack Memory (local variable - reference)
        // 'localReference' variable itself is on Stack
        // STORED IN: Heap Memory (actual object)
        // The actual JVMMemoryDemo object is created in Heap
        JVMMemoryDemo obj1 = new JVMMemoryDemo(1, "Object1");
        
        // STORED IN: Stack Memory (reference variable)
        // STORED IN: Heap Memory (new object)
        JVMMemoryDemo obj2 = new JVMMemoryDemo(2, "Object2");
        
        // STORED IN: String Pool (Heap Memory - special area)
        // String literals are stored in String Constant Pool
        String literal = "com.example.customclassloader.Hello World";
        
        // STORED IN: Heap Memory (new String object)
        // 'new String()' creates object in regular Heap (not pool initially)
        String heapString = new String("com.example.customclassloader.Hello Heap");
        
        // STORED IN: Stack Memory (local array reference)
        // STORED IN: Heap Memory (actual array object and its elements)
        int[] numbers = {10, 20, 30, 40, 50};
        
        // Method call - demonstrates stack frame creation
        obj1.demonstrateStackFrame(100, "StackDemo");
        
        // Demonstrate primitive vs reference storage
        obj1.primitiveVsReference();

        //int result = JVMMemoryDemo.recursiveMethod(1000000);
        //System.out.println(result);

        // Display memory locations conceptually
        System.out.println("\n=== Memory Storage Summary ===");
        System.out.println("Static variables: Method Area/Metaspace (Heap)");
        System.out.println("Instance variables: Heap (as part of object)");
        System.out.println("Local variables (primitives): Stack");
        System.out.println("Local variables (references): Stack");
        System.out.println("Objects: Heap");
        System.out.println("Arrays: Heap");
        System.out.println("String literals: String Pool (Heap)");
        System.out.println("Method code: Method Area/Metaspace");
    }
    
    public void demonstrateStackFrame(int param1, String param2) {
        // When this method is called, a new Stack Frame is created
        
        // STORED IN: Stack Memory (in this method's stack frame)
        // Method parameters are stored in the stack frame
        
        // STORED IN: Stack Memory (local variable in stack frame)
        int localVar = param1 * 2;
        
        // STORED IN: Stack Memory (reference variable)
        // STORED IN: Heap Memory (StringBuilder object)
        StringBuilder sb = new StringBuilder();
        
        sb.append("Parameter: ").append(param2);
        sb.append(", Local var: ").append(localVar);
        
        System.out.println(sb.toString());
        
        // When method returns, this entire stack frame is popped off
        // All local variables in this frame are destroyed
    }
    
    public void primitiveVsReference() {
        System.out.println("\n=== Primitive vs Reference Storage ===");
        
        // PRIMITIVE TYPES - Stored directly on Stack
        byte byteVar = 127;           // Stack: 1 byte
        short shortVar = 32000;       // Stack: 2 bytes
        int intVar = 100000;          // Stack: 4 bytes
        long longVar = 100000L;       // Stack: 8 bytes
        float floatVar = 3.14f;       // Stack: 4 bytes
        double doubleVar = 3.14159;   // Stack: 8 bytes
        char charVar = 'A';           // Stack: 2 bytes
        boolean boolVar = true;       // Stack: 1 bit (implementation dependent)
        
        System.out.println("Primitives stored on Stack:");
        System.out.println("byte: " + byteVar + " (1 byte on stack)");
        System.out.println("int: " + intVar + " (4 bytes on stack)");
        System.out.println("double: " + doubleVar + " (8 bytes on stack)");
        
        // REFERENCE TYPES - Reference on Stack, Object in Heap
        Integer integerObj = 500;     // Stack: reference, Heap: Integer object
        String stringObj = "Test";    // Stack: reference, Heap: String object
        int[] arrayObj = {1, 2, 3};   // Stack: reference, Heap: array object
        
        System.out.println("\nReference types:");
        System.out.println("Integer object - Reference on Stack, Object in Heap");
        System.out.println("String object - Reference on Stack, Object in Heap");
        System.out.println("Array object - Reference on Stack, Object in Heap");
    }
    
    // This method demonstrates recursion and stack memory
    public static int recursiveMethod(int n) {
        // Each recursive call creates a new Stack Frame
        // STORED IN: Stack Memory (new frame for each call)
        
        if (n <= 0) {
            return 0;
        }
        
        // STORED IN: Stack Memory (local variable in current frame)
        int result = n + recursiveMethod(n - 1);
        
        // Each frame is popped when method returns
        return result;
    }
}

/**
 * DETAILED MEMORY BREAKDOWN:
 * 
 * 1. METHOD AREA / METASPACE (Part of Heap in modern JVMs):
 *    - Class metadata (class structure, methods, fields)
 *    - Static variables
 *    - Static final constants
 *    - Runtime constant pool
 *    - Method bytecode
 * 
 * 2. HEAP MEMORY:
 *    - All objects (created with 'new' keyword)
 *    - Instance variables (as part of objects)
 *    - Arrays and array elements
 *    - String Pool (special area for string literals)
 * 
 * 3. STACK MEMORY:
 *    - Method call frames
 *    - Local variables (primitives - actual values)
 *    - Local variables (references - pointer to heap object)
 *    - Method parameters
 *    - Intermediate results of operations
 * 
 * 4. PC REGISTER (Program Counter):
 *    - Address of current instruction being executed
 *    - One per thread
 * 
 * 5. NATIVE METHOD STACK:
 *    - Used for native methods (written in C/C++)
 * 
 * MEMORY ALLOCATION EXAMPLES:
 * 
 * int x = 5;
 * - 'x' and value '5' stored directly on Stack (4 bytes)
 * 
 * String s = "com.example.customclassloader.Hello";
 * - 's' reference stored on Stack (4 or 8 bytes depending on JVM)
 * - "com.example.customclassloader.Hello" String object stored in String Pool in Heap
 * 
 * Person p = new Person();
 * - 'p' reference stored on Stack
 * - Person object stored in Heap
 * - Person's instance variables stored within the object in Heap
 * 
 * static int count = 0;
 * - 'count' stored in Method Area/Metaspace
 * - Shared across all instances of the class
 */
