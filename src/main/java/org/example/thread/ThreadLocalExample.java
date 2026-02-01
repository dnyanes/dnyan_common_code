package org.example.thread;

public class ThreadLocalExample {
    private static ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 0);

    public static void main(String[] args) {

        /*
        In Java, a ThreadLocal provides thread-local variables.
        This means that every thread that accesses a ThreadLocal instance has its own,
        independently initialized copy of the variable.
        This is a mechanism to achieve thread safety without synchronization, as no data is
        shared between threads.

        Key Concepts
        Thread Isolation:
        Unlike normal variables, which are shared among all threads, a ThreadLocal ensures that
        each thread operates on its own private copy of the variable's value.

        No Synchronization Needed:
        Since each thread has isolated data, you avoid the complexities and performance overhead
        of explicit synchronization mechanisms (like locks or mutexes).

        Scoped Access:
        It allows you to store and access data (like a user ID, transaction ID, or
        database connection) throughout a thread's execution path without explicitly passing it
        as a method parameter through every layer of your application's code.

        Common Use Cases
        Session Management:
        Storing user-specific information (e.g., authentication tokens) in web applications
        where each request is handled by a separate thread.

        Database Connections:
        Ensuring each thread uses its dedicated database connection, which is often not
        thread-safe, without relying on complex connection pooling or explicit synchronization.

        Non-Thread-Safe Objects:
        Providing each thread with its own instance of classes that
        are not thread-safe, such as SimpleDateFormat for date formatting,
        thereby avoiding potential data corruption issues.
Important Methods

T get() :
Returns the current thread's copy of the variable. If no value has been set, it returns an
initial value (default is null or a value provided by initialValue() or withInitial()).

void set(T value):
	Sets the current thread's copy of the variable to the specified value.

void remove():
Removes the value for the current thread. This is crucial for preventing memory leaks,
especially when using thread pools.

static <S> ThreadLocal<S> withInitial(Supplier<? extends S> supplier)
Creates a ThreadLocal instance with an initial value determined by the provided Supplier.

Best Practices
Always call remove(): In environments with thread pools (like application servers),
failing to call remove() after use can lead to memory leaks or data leaking into subsequent,
unrelated tasks run by the same pooled thread.

Use sparingly:
While useful, excessive use of ThreadLocal can make data flow harder to trace and create hidden
dependencies, potentially leading to tightly coupled code.

Consider Scoped Values (JDK 21+):
Java 21 introduced Scoped Values as a more robust, performance-efficient, and less error-prone
alternative to ThreadLocal for passing immutable thread-local data.
*/
        /*
        Every thread has ThreadLocalMap to store theadlocal value with TheadLocal reference;
        Map<ThreadLocal, value>
        when you call set() method data get added in ThreadLocalMap
        when you call get() method, you will get threadLocal variable value.
         */
        Runnable task = () -> {
            int value = threadLocal.get();
            threadLocal.set(value + 1);
            System.out.println(Thread.currentThread().getName() + " : " + threadLocal.get());
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");

        t1.start();
        t2.start();
        t3.start();
    }
}
