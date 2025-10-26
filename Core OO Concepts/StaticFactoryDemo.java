import java.time.LocalDate;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StaticFactoryDemo {
	public static void main(String[] args) {
		// Example 1: java.util.Date (legacy API)
		Date d = new Date();
		// The Date class has many overloaded constructors.
		// For example:
		//   - No-argument constructor → current time
		//   - Constructor with long → epoch time (milliseconds since Jan 1, 1970)
		// These are not very intuitive, and the documentation needs to be checked to understand them.

		// Example 2: java.time.LocalDate (Java 8+)
		LocalDate ld = LocalDate.now();
		// Java 8 introduced LocalDate and other time classes with static factory methods.
		// Static methods can have meaningful names (unlike constructors).
		// They often hide constructors (which may be private) and improve readability.

		// Note: Epoch time is Jan 1, 1970.
		// For timestamps before the epoch, negative values are used.

		// Example 3: Thread pools
		ExecutorService threadPool = Executors.newFixedThreadPool(4);
		// Executors provides static factory methods to create thread pools, hiding the underlying implementation.
	}
}
