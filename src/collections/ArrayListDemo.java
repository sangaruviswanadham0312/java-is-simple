package collections;

import java.util.ArrayList;
import java.util.Collection;
public class ArrayListDemo {
	public static void main(String[] args) {
		Collection<Object> data=new ArrayList<>();
		data.add(10);
		data.add(20);
		data.add(30);
		data.add("Vishwa");
		data.add("MCA");
		data.add("AITAM");
   System.out.println("ArrayList Elements:");
   for(Object obj:data) {
	   System.out.println(obj);
   }
	}

}
