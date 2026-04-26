import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    
 public static void main(String[] args) {
   PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(10);
        pq.add(15);
        pq.add(30);

        System.out.println("Min-Heap Priority Queue: " + pq);
        System.out.println("Removed (Min): " + pq.poll());
        System.out.println("After removal: " + pq);

        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        maxPQ.add(10);
        maxPQ.add(15);
        maxPQ.add(30);
        System.out.println("Max-Heap Priority Queue: " + maxPQ);
    }
}
