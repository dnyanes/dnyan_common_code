package org.example.dnyan.workspace;


public class StringLiteralAndEqualityCheck {

	public static void main(String[] args) {
		
		/**
		== Operator for String Comparison:
		The == operator, when used with objects (including String objects), compares the references of the objects. It determines whether
         two references point to the exact same object in memory.
		For strings, this means str1 == str2 will return true only if str1 and str2 are references to the same String object instance.
         If they are distinct objects, even if their content is identical, == will return false.
		
		String.intern() Method:
		The String.intern() method is used to explicitly manage the String Pool. The String Pool is a special area in the Java heap where
         unique string literals are stored.
		When intern() is called on a string, it checks if an identical string already exists in the String Pool.
		If a matching string is found, intern() returns a reference to that existing string in the pool.
		If no matching string is found, the current string object is added to the pool, and a reference to it is returned.
		This mechanism ensures that only one instance of each unique string literal exists in the String Pool.
		
		Comparison and Relationship:
		== and intern(): The intern() method is crucial for making == comparisons work as expected for strings with identical content. 
		If you intern() two strings with the same value, the == operator will then return true because both references will point to 
		the single instance in the String Pool.
		
		equals() vs. == with intern(): While intern() allows you to use == for content-based comparison of interned strings, 
		the standard and recommended way to compare string content in Java is using the equals() method. equals() always compares 
		the actual character sequences, regardless of whether the strings are interned or not.
		
		
		**/
	    String s1 = new String("hello");
	    String s2 = new String("hello");

	    System.out.println(s1 == s2); // Output: false (different objects)

	    String s3 = s1.intern();
	    String s4 = s2.intern();

	    System.out.println(s3 == s4); // Output: true (both refer to the interned "hello")
	    
	    String s5 = "print";
	    String s6 = "print";
	    
	    System.out.println(s5 == s6); // Output: true
	    
	    System.out.println(s5.equals(s6)); // Output: true
	    
	    /**
	     * 1. Integer Reference Comparison with ==:
			When you compare Integer objects (wrapper class for primitive int) using ==, you are comparing their references, 
			not their primitive values. This means == checks if two Integer variables point to the exact same object in memory.
	     */
	    
	    Integer a = 100;
	    Integer b = 100;
	    Integer c = 200;
	    Integer d = 200;

	    System.out.println(a == b); // true (due to Integer caching for values -128 to 127)
	    System.out.println(c == d); // false (values outside the caching range)
	    
	    /*
	     * Integer Caching: Java caches Integer objects for values between -128 and 127 (inclusive). When you create Integer objects within this range,
	     * the JVM often reuses existing objects from a pool, leading to == returning true for identical values.
			Outside Caching Range: For values outside this range, new Integer objects are typically created, so == will return false even if the
			* primitive values are the same.
			Proper Comparison: To compare the values of Integer objects, always use the equals() method: a.equals(b).
	     */
	    //older deprecated in spring 5
	   /* RestTemplate restTemplate = new RestTemplate();
	    String result = restTemplate.getForObject(
	    "http://books-service/books/1", String.class);
	    
	    //Modern 
	    
	    WebClient client = WebClient.create("http://books-service");
	    Book book = client.get()
	    .uri("/books/1")
	    .retrieve()
	    .bodyToMono(Book.class)
	    .block();
	    
	    // Feign Client
	    
	    @EnableFeignClients
	    @SpringBootApplication
	    public class StudentServiceApplication { }


	    @FeignClient(name = "books-service")
	    public interface BookClient {
	    @GetMapping("/books/{id}")
	    Book getBook(@PathVariable("id") Long id);
	    }
	    
	    */
	    
	    Runtime rt = Runtime.getRuntime();
	    long totalMemory = rt.totalMemory(); // Total memory available to the JVM
	    System.out.println("total Memory: " + totalMemory / (1024 * 1024) + " MB");
	    long freeMemory = rt.freeMemory();   // Free memory within the JVM
	    System.out.println("free Memory: " + freeMemory / (1024 * 1024) + " MB");
	    long usedMemory = totalMemory - freeMemory; // Used memory within the JVM

	    System.out.println("Used Memory: " + usedMemory / (1024 * 1024) + " MB");
	}
}
