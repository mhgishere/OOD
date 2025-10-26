import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Interface Segregation Principle (ISP)
// "Clients should not be forced to depend on interfaces they do not use."
public class ISP {

	public static void fifoAlgo(Queue q) {
		q.offer("add to end");
		q.peek();
		q.poll();
	}

	public static void indexAlgo(List l) {
		l.add(0, "new first");
		l.get(0);
		l.remove(0);
	}

	public static void main(String[] args) {
		LinkedList ll = new LinkedList<>();
		fifoAlgo(ll);
		indexAlgo(ll);

		// Person who wrote ll knew that it could support fifo and index based algo.
		// he wrote fifo based and indexed based methods in same class.
		// suppose user wants to use ll as a queue (fifo), but he has access to functions that are related to index based operations as well.
		// user might get confused on how to use it ? As fifo or index based since both are available.
		// Designers realized this, hence all fifo based operations are in Queue and all index based operations are in List

		// Queue q = new LinkedList();
		// fifoAlgo(q);
		// User only sees relevant methods, based on what they need.
	}
}
