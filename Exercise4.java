package Day5;
import java.util.LinkedList;
public class Exercise4 {
    public static void main(String[] args) {
        LinkedList<String> customers = new LinkedList<>();
        customers.add("Navaneetha");
        customers.add("Bavana");
        customers.add("Logapriya");
        customers.add("Mithra");
        customers.add("Gopi");
        customers.addFirst("Harini");
        customers.addLast("Naani");
        System.out.println("First Customer: " + customers.getFirst());
        System.out.println("Last Customer: " + customers.getLast());
        customers.removeFirst();
        System.out.println("After Removing First Customer: " + customers);
        customers.removeLast();
        System.out.println("After Removing Last Customer: " + customers);
        System.out.println("Contains Gopi? " + customers.contains("Gopi"));
        System.out.println("Number of Customers: " + customers.size());
        System.out.println("Customer List: " + customers);
    }
}