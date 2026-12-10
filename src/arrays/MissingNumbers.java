package arrays;

import java.util.ArrayList;

public class MissingNumbers {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(40);
        list.add(98);
        list.add(100);
        System.out.println("Given ArrayList: " + list);
        System.out.print("Missing Numbers: ");
       for (int i = 1; i <= 100; i++) {
            if (!list.contains(i)) {
                System.out.print(i + " ");
            }
        }
    }
}