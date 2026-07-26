# Java Threads - Complete Study Guide

## 1. Thread Fundamentals

### What is a Thread?
- **Definition**: An independent program of execution
- **Multithreading**: Executing more than one thread at a time
- **Key Characteristic**: Each thread is independent and has its own execution path

### Why Use Threads?

#### **Without Threads:**
- Tasks execute sequentially (one after another)
- CPU resources are wasted during waiting operations
- Poor resource utilization

#### **With Threads:**
- Multiple tasks execute concurrently
- Better CPU (Central Processing Unit) utilization
- Faster application performance
- Background processing possible

### Real-World Applications of Threads

- **Banking Applications** → Transaction processing
- **Web Servers** → Handling multiple client requests
- **Spring Boot APIs** → Request handling
- **Video Streaming** → Buffering and playback
- **WhatsApp** → Sending/receiving notifications

---

## 2. Java Application Startup

### JVM Thread Creation Flow
```
1. JVM starts
   ↓
2. JVM creates a process
   ↓
3. Inside the process, JVM creates a main thread
   ↓
4. main() method runs on that thread
```

---

## 3. Process vs Thread

### **Process**
- Independent program
- Heavyweight
- Separate memory space
- Slow creation
- Has its own address space

### **Thread**
- Part of a process
- Lightweight
- Shared memory (with other threads in the same process)
- Fast creation
- All threads share the same address space

---

## 4. Types of Threads

### 1. **User Threads**
- Created by developers
- Examples:
  - API request thread
  - Worker thread

### 2. **Daemon Threads**
- Work in background
- System threads that support main application
- Examples:
  - Garbage Collector
  - Monitoring Thread
- Enable with: `thread.setDaemon(true)`

---

## 5. Creating Threads in Java

### **Method 1: Extending Thread Class**

```java
class MyThread extends Thread {
    public void run() {
        // Thread logic
    }
}

// Usage
MyThread t1 = new MyThread();
t1.start();  // Start the thread
```

**Difference: run() vs start()**
- `t1.run()` - Executes like a normal method (NOT a new thread)
- `t1.start()` - Creates a separate thread internally

### **Internal Flow of start() Method**
```
start() is called
    ↓
JVM creates a new thread
    ↓
Thread scheduler allocates CPU to new thread
    ↓
run() method executes
```

### **Method 2: Implementing Runnable Interface**

```java
class Employee extends Person implements Runnable {
    public void run() {
        // Thread logic
    }
}

// Usage
Thread t = new Thread(new Employee());
t.start();
```

**Advantages of Runnable:**
- Can implement multiple interfaces
- Can extend another class (single inheritance)
- More flexible than extending Thread class
- Preferred approach in real-world applications

**Note**: Java doesn't support multiple inheritance, so if you extend Thread class, you cannot extend another class.

### **Method 3: Using Lambda Expression (Java 8+)**

```java
Thread t = new Thread(() -> {
    // Thread logic
});
t.start();
```

---

## 6. Thread Lifecycle

### **5 States of a Thread**

#### **1. NEW State**
- Thread object created but not started
- Example: `Thread t = new Thread();`

#### **2. RUNNABLE State**
- After calling `start()` method
- JVM creates a new thread and assigns CPU
- Thread is ready to be executed but waiting for CPU allocation

#### **3. RUNNING State**
- Thread actively executing the `run()` method
- Currently has CPU time allocated

#### **4. BLOCKED/WAITING State**
- Thread temporarily inactive
- Caused by methods like:
  - `sleep(milliseconds)` - Pause execution for specified time
  - `wait()` - Wait for notification from another thread
  - `join()` - Wait for another thread to complete
  - `synchronized` - Waiting for lock
  - `yield()` - Give chance to other threads

#### **5. TERMINATED State**
- Thread completed its execution
- No longer running

### **State Transition Diagram**
```
NEW → (start()) → RUNNABLE → (CPU allocation) → RUNNING 
                      ↑                             ↓
                      └─ (sleep/wait/join) ← BLOCKED/WAITING
                                                    ↓
                                            TERMINATED
```

---

## 7. Thread Scheduler

### **Role of Thread Scheduler**
- Decides which thread gets CPU time
- Determines how long a thread runs
- Part of the JVM

### **Scheduler Behavior Depends On**
- Operating System (OS)
- JVM implementation
- Cannot be directly controlled by programmer

---

## 8. Thread Methods

### **Key Thread Methods**

| Method | Purpose |
|--------|---------|
| `start()` | Start a new thread |
| `run()` | Contains thread logic/code |
| `sleep(milliseconds)` | Pause thread for specified time |
| `join()` | Wait for thread to complete |
| `interrupt()` | Interrupt a running thread |
| `yield()` | Give chance to other threads |
| `setPriority(int)` | Set thread priority (1-10) |
| `getPriority()` | Get thread priority |

### **Detailed Method Explanations**

#### **sleep()**
- Pauses thread execution for specified milliseconds
- Holds the lock (if in synchronized block)
- `Thread.sleep(1000);` // Sleep for 1 second

#### **join()**
- Main thread waits for joined thread to complete
- Example:
  ```java
  Thread t1 = new Thread(...);
  t1.start();
  t1.join(); // Main thread waits for t1 to finish
  ```

#### **yield()**
- Thread voluntarily gives up CPU time
- Allows other threads to execute
- Only effective when scheduler has heavy load
- No guarantee other threads will run

---

## 9. Synchronization in Java

### **Problems Without Synchronization**

1. **Race Condition**
   - Multiple threads access shared resource simultaneously
   - Unpredictable results

2. **Data Inconsistency**
   - Corrupted or inconsistent state
   - Threads overwrite each other's changes

3. **Corruption**
   - Complete data loss or damage

### **Definition**
An object that doesn't allow multiple threads to access resources at the same time.

### **Three Ways to Achieve Synchronization**

#### **1. Synchronized Method (Object-Level Lock)**
```java
public synchronized void print() {
    // Only one thread can execute at a time
}
```
- Locks the entire object
- Only one thread per object can execute

#### **2. Synchronized Block (Block-Level Lock)**
```java
public void print() {
    synchronized(this) {
        // Critical section - only one thread at a time
        System.out.println("Critical section");
    }
}
```
- More fine-grained control
- Only locks critical section, not entire method
- Better performance

#### **3. Static Synchronization (Class-Level Lock)**
```java
public static synchronized void test() {
    // Class-level lock
}
```
- Locks the Class object, not instance
- All threads of the class share one lock
- Only one thread can execute any synchronized static method

### **Thread Safety**

#### **What is Thread Safe?**
- Shared object accessed by multiple threads without data inconsistency
- Instance variables are NOT thread-safe by default

#### **Local variables are ALWAYS thread-safe** (each thread has its own copy)

#### **How to Achieve Thread Safety**
- Use synchronization
- Avoid sharing mutable objects
- Use thread-safe classes

#### **Examples of Thread-Safe Classes**
- `StringBuffer` (synchronized version of String)
- `ConcurrentHashMap` (thread-safe Map)
- `AtomicInteger` (atomic operations)

---

## 10. Inter-Thread Communication

### **wait() / notify() / notifyAll()**

#### **wait()**
- Current thread waits/sleeps
- **Releases the lock** (allows other threads to access)
- Thread stays in waiting state until notified

#### **notify()**
- Wakes up ONE waiting thread
- Must be called from synchronized context

#### **notifyAll()**
- Wakes up ALL waiting threads
- Most commonly used

**Important**: Must be used inside synchronized block/method

### **Example Flow**
```
Thread 1: Acquires lock → wait() → Releases lock → Waits for notification
Thread 2: Acquires lock → notify() → Releases lock
Thread 1: Wakes up → Acquires lock → Continues execution
```

---

## 11. Deadlock

### **What is Deadlock?**
- Two threads permanently blocked
- Thread 1 holds Resource A, waiting for Resource B
- Thread 2 holds Resource B, waiting for Resource A
- Both wait forever

### **Can Deadlock Be Reversed?**
- **NO** - Once deadlock occurs, it cannot be reverted

### **How to Avoid Deadlocks**

1. **Maintain Lock Ordering**
   - Always acquire locks in same order
   - Prevents circular wait

2. **Avoid Nested Locks**
   - Don't call synchronized method from another synchronized method

3. **Use Timeout Locks**
   - Release locks if timeout occurs

4. **Keep Synchronized Blocks Small**
   - Minimize lock holding time

---

## 12. Thread Priority

### **Priority Levels**
- Range: 1 to 10
- Default: 5 (NORM_PRIORITY)
- MIN_PRIORITY = 1
- MAX_PRIORITY = 10
- NORM_PRIORITY = 5

### **Methods**
```java
t1.setPriority(Thread.MAX_PRIORITY);  // Set priority
int priority = t1.getPriority();       // Get priority
```

---

## 13. Modern Java Concurrency

### **ExecutorService**
- Manages thread pool automatically
- No need to manually create threads
- Preferred approach

### **ThreadPool**
- Reuses threads instead of creating new ones
- Better performance
- Resource management

### **CompletableFuture**
- Asynchronous computation
- Non-blocking operations

### **ForkJoinPool**
- Divide and conquer approach
- Process large tasks in parallel

### **Why Thread Pool is Better?**
- Creating threads manually is expensive
- **Benefits:**
  1. Reuse threads
  2. Better performance
  3. Resource management
  4. Controlled concurrency

---

## 14. Callable vs Runnable

### **Runnable**
- Is an interface
- No return value
- Cannot throw checked exceptions
- Old way (pre-Java 5)

### **Callable**
- Generic interface: `Callable<T>`
- Returns a value of type T
- Can throw exceptions
- Returns `Future` object
- Modern approach (Java 5+)

### **Comparison**
| Feature | Runnable | Callable |
|---------|----------|----------|
| Return Value | No | Yes |
| Exceptions | No (unchecked only) | Yes (checked) |
| Interface | Old | Modern |
| Used with | Thread | ExecutorService |

---

## 15. Multithreading Best Practices

### **DO:**
✅ Prefer ExecutorService over manual threads  
✅ Keep shared data minimal  
✅ Use immutable objects  
✅ Use concurrent collections (ConcurrentHashMap, etc.)  
✅ Use synchronization only when needed  
✅ Keep synchronized blocks small  

### **DON'T:**
❌ Create too many threads  
❌ Over-synchronize applications  
❌ Ignore deadlock potential  
❌ Share mutable objects carelessly  
❌ Use Thread.stop() (deprecated)  

---

## 16. Important Interview Questions

### **Basic Concepts**
1. **Difference between process and thread**
   - Process: Independent, heavyweight, separate memory
   - Thread: Part of process, lightweight, shared memory

2. **Difference between start() and run()**
   - start(): Creates new thread
   - run(): Executes like normal method (no new thread)

3. **Why is Runnable preferred?**
   - Can implement multiple interfaces
   - Can extend another class
   - More flexible

### **Synchronization & Concurrency**
4. **What is synchronization?**
   - Mechanism to prevent multiple threads from accessing shared resource simultaneously

5. **What is deadlock?**
   - Two or more threads permanently blocked waiting for resources held by each other

6. **What is race condition?**
   - Multiple threads accessing shared resource without synchronization
   - Unpredictable behavior

7. **Difference between wait() and sleep()?**
   - `sleep()`: Holds the lock, doesn't release it
   - `wait()`: Releases the lock, allows others to acquire

8. **What is thread safety?**
   - Object can be safely accessed by multiple threads without data inconsistency

### **Advanced Concepts**
9. **Difference between Callable and Runnable?**
   - Callable: Returns value, can throw exceptions
   - Runnable: No return, cannot throw checked exceptions

10. **What is ExecutorService?**
    - Manages thread pool, provides better resource management than manual threading

---

## 17. Quick Reference

### **Thread States Quick Look**
```
NEW → RUNNABLE → RUNNING → BLOCKED/WAITING → TERMINATED
```

### **Synchronization Methods Quick Look**
```
Synchronized Method → Object-level lock
Synchronized Block  → Block-level lock  
Static Synchronized → Class-level lock
```

### **Common Exceptions**
- `InterruptedException` - When thread is interrupted
- `IllegalThreadStateException` - Invalid thread state
- `IllegalMonitorStateException` - wait/notify used outside synchronized

---

## 18. Summary

Threads are fundamental to building responsive and efficient Java applications. Key takeaways:

1. **Always use threads for concurrent operations**
2. **Prefer Runnable over extending Thread**
3. **Use ExecutorService instead of manual threading**
4. **Synchronize only shared mutable state**
5. **Avoid deadlocks through proper design**
6. **Use thread-safe collections when needed**

Happy threading! 🚀

