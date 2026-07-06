package Day5;
import java.util.ArrayList;
public class Exercise1 {
	public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Navaneetha");
        students.add("Bavana");
        students.add("Logapriya");
        students.add("Mithra");
        students.add("Gopi");
        System.out.println("Student Names: " + students);
        students.add("Navaneetha");
        students.add(null);
        System.out.println("Updated List: " + students);
        System.out.println("Size of the List: " + students.size());
	}
}
