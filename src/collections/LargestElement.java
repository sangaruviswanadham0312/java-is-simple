package collections;

import java.util.ArrayList;

public class LargestElement {
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(50);
		al.add(20);
		al.add(80);
		al.add(30);
		int largest = al.get(0);
		for (int i = 1; i < al.size(); i++) {
			if (al.get(i) > largest) {
				largest = al.get(i);
			}
		}
		System.out.println("ArrayList: " + al);
		System.out.println("Largest Element: " + largest);
	}
}
