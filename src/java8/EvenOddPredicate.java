package java8;

import java.util.function.Predicate;

public class EvenOddPredicate {
	public static void main(String[] args) {
		Predicate<Integer> p=n->n%2==0;
		int num=12;
		if(p.test(num)){
			System.out.println(num+" is even Number");
		}else {
			System.out.println(num+" is odd Number");
		}
	}

}
