package oops.Exception;

import java.util.ArrayList;
import java.util.List;

public class FrequencyOfNumber {

	public static void main(String[] args) {
	List<Integer>numbers=new ArrayList();
	numbers.add(10);
	numbers.add(20);
	numbers.add(10);
	numbers.add(30);
	numbers.add(20);
	numbers.add(10);
	numbers.add(40);
	numbers.add(30);
	System.out.println("List Elements:"+numbers);
	for(int i=0;i<numbers.size();i++) {
		int count=0;
		int num=numbers.get(i);
		if(numbers.subList(0, i).contains(num)) {
			continue;
		}
		for(int j=0;j<numbers.size();j++) {
			if(num==numbers.get(j)) {
				count++;
			}
		}
		System.out.println(num+" occurs "+count+" items");
	}
	

	}

}
