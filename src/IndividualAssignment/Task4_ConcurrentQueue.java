package IndividualAssignment;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Task4_ConcurrentQueue {
    public static void main(String[] args){
        //ConcurrentLinkedQueue for pending registration requests
        ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();
        //1. Add registration requests into the queue
        for(int i=1; i<=10; i++){
            requestQueue.offer("Request #" + i + " - Student S" + String.format("%03d", i) + "  wants STIWK3014");
        }
        //2. Display the first request waiting to be processed
        System.out.println("First request (peek）： " + requestQueue.peek());
        //3. Process and remove requests one by one until empty
        System.out.println("\n===== Processing Requests =====");
        while(!requestQueue.isEmpty()){
            String request = requestQueue.poll();
            System.out.println("Processed:  " + request);
        }
        System.out.println("\nQueue empty? " + requestQueue.isEmpty());
    }
}
