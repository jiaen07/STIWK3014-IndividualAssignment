package IndividualAssignment;
import java.util.concurrent.ConcurrentHashMap;

public class Task3_ConcurrentMap {
    public static void main(String[] args){
        //ConcurrentHashMap: key = Student ID, value =  Course Code
        ConcurrentHashMap<String, String> registrations = new ConcurrentHashMap<>();
        //1. Add at least 50 student-course records
        String[] courses = {"STIWK3014", "STIWK2014", "STIWK3024", "STIWK3034", "STIWK3044"};
        for(int i=1; i<=50; i++){
            String studentID = String.format("S%03d", i);
            String course = courses[(i-1)%courses.length];
            registrations.put(studentID, course);
        }
        //2. Retrieve the course registered by a specific student
        System.out.println("Course for S010: " + registrations.get("S010"));
        //3. Update the course of a student
        registrations.replace("S010", "STIWK3044");
        System.out.println("After update, S010 -> " + registrations.get("S010"));
        //4. Check whether a student ID exists
        System.out.println("Does S025 exist? " + registrations.containsKey("S025"));
        System.out.println("Does S999 exist? " + registrations.containsKey("S999"));
        //5. Remove a student registration
        registrations.remove("S050");
        System.out.println("After removing S050, size = " + registrations.size());
        //6. Dsiplay all registrations
        System.out.println("\n=== All Registrations ===");
        registrations.forEach((id,course) -> System.out.println(id + "->" + course));
    }
}
