package IndividualAssignment;

import java.util.concurrent.CopyOnWriteArrayList;

public class Task1_ConcurrentList{
    public static void main(String[] args){
        //Create a CopyOnWriteArrayList to store registration records
        CopyOnWriteArrayList<String> registrations = new CopyOnWriteArrayList<>();

        //1. Add at least 50 course registration records
        String[] courses = {"STIWK3014", "STIWK2014", "STIWK3024", "STIWK3034", "STIWK3044"};
        for(int i=1; i<=50; i++){
            String course = courses[(i-1)%courses.length];
            registrations.add("Student" + i + " -> " + course);
        }
        //2. Display all registration records
        System.out.println("====== All Registration Records ======");
        registrations.forEach(System.out::println);
        //3. Display the total number of registration requests
        System.out.println("\nTotal registration requests: " + registrations.size());
        //4. Check whether a specific course exists in the list
        boolean exists = registrations.contains("Student10 -> STIWK3014");
        System.out.println("Does reocrd 'Student10 -> STIWK3014' exist? " + exists);
        //5. Retrieve and display the registration record at index position 10
        System.out.println("Record at index 10: " + registrations.get(10));
    }
}
