import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
       ArrayList<String> students = new ArrayList<>();
       students.add("Abebe");
       students.add("Meron");
       students.add("Dawit");
       students.add("Sara");
       students.add("John");

       for (String student : students) {
        System.out.println(student);

       }

       students.remove("John");

       for (String student : students) {
        System.out.println(student);

       }

       students.set(1, "Maria");

       System.out.println(students.contains("Mulu"));
       System.out.println(students.size());
    }
}
