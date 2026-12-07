package arrays;
import java.util.ArrayList;
public class Collection {
    public static void main(String[] args) {
        java.util.Collection<String> names = new ArrayList<>();
        names.add("Vishwa");
        names.add("Chitti");
        names.add("Bhupathi");
        names.add("Lohi");
        System.out.println("Collection Elements: " + names);
        System.out.println("Size: " + names.size());
        System.out.println("Contains Vishwa: " + names.contains("Vishwa"));
        names.remove("Rama");
        System.out.println("After Removing: " + names);
        System.out.println("Collection Elements:");
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println("Is Empty: " + names.isEmpty());
        names.clear();
        System.out.println("After Clear: " + names);
    }
}
