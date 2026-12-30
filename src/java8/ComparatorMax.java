package java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparatorMax {

	public static void main(String[] args) {
	List<Integer> List=Arrays.asList(10,80,30,70,60);
      Integer max= List.stream()
    		  .max(Comparator.naturalOrder())
    		  .get();
      System.out.println("Maximum Element:"+max);
	}

}
