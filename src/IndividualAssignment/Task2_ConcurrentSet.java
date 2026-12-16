package IndividualAssignment;
import java.util.concurrent.ConcurrentSkipListSet;

public class Task2_ConcurrentSet {
    public static void main(String[] args){
        //Concurrent Set implementation (thread-safe, sorted)
        ConcurrentSkipListSet<String> courseCodes = new ConcurrentSkipListSet<>();
        //1. Add course codes
        courseCodes.add("STIWK3014");
        courseCodes.add("STIWK2014");
        courseCodes.add("STIWK3024");
        courseCodes.add("STIWK3034");
        courseCodes.add("STIWK3044");
        //2. Attempt to add duplicate course codes
        boolean added1 = courseCodes.add("STIWK3014");//duplicate
        boolean added2 = courseCodes.add("STIWK2014");//duplicate
        System.out.println("Duplicate STIWK3014 added? " + added1);
        System.out.println("Duplicate STIWK2014 added?" + added2);
        //3. Display all unique course codes
        System.out.println("\n========== Unique Course Codes ==========");
        courseCodes.forEach(System.out::println);
        //4. Check whether a course code exists
        System.out.println("\nContains STIWK3024? " + courseCodes.contains("STIWK3024"));
        //5. Remove one course code
        courseCodes.remove("STIWK3034");
        System.out.println("After removing STIWK3034, size = " + courseCodes.size());
        System.out.println("Final set: " + courseCodes);
    }
}
