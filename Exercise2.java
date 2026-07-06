package Day5;
import java.util.ArrayList;
public class Exercise2 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Navaneetha");
        students.add("Bavana");
        students.add("Logapriya");
        students.add("Mithra");
        students.add("Gopi");
        System.out.println("Student List: " + students);
        students.add(2, "Naani");
        System.out.println("After Adding Naani: " + students);
        students.remove("Naani");
        System.out.println("After Removing Naani: " + students);
        System.out.println("Contains Mithra? " + students.contains("Mithra"));
        System.out.println("Index of Logapriya: " + students.indexOf("Logapriya"));
        students.set(1, "Harini");
        System.out.println("After Replacing: " + students);
        System.out.println("Student at index 2: " + students.get(2));
        System.out.println("Is List Empty? " + students.isEmpty());
        System.out.println("Total Students: " + students.size());
        students.clear();
        System.out.println("After Clear: " + students);
    }
}