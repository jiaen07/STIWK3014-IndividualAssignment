package IndividualAssignment;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class Task5_ParallelStream {
    public static void main(String[] args){
        //Rebuild the same 50-record map from Task3
        ConcurrentHashMap<String, String> registrations = new ConcurrentHashMap<>();
        String[] courses = {"STIWK3014", "STIWK2014", "STIWK3024", "STIWK3034", "STIWK3044"};
        for(int i=1; i<=50; i++){
            registrations.put(String.format("S%03d", i),courses[(i-1)%courses.length]);
        }
        //1. Count the number of students registered for each course
        System.out.println("===== Students per Course =====");
        for(String course : courses){
            long count = registrations.values().parallelStream().filter(c->c.equals(course)).count();
            System.out.println(course + ": " + count);
        }
        //2. Identify the most popular course
        String mostPopular = registrations.values().parallelStream().collect(java.util.stream.Collectors.groupingByConcurrent(c->c, java.util.stream.Collectors.counting())).entrySet().parallelStream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse("None");
        System.out.println("\nMost popular course: " + mostPopular);
        //3. Display thread names used during processing
        System.out.println("\n===== Thread Names Used =====");
        registrations.values().parallelStream().forEach(c->System.out.println(Thread.currentThread().getName() + " processed " + c));
    }
}
