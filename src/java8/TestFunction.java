package java8;

import java.util.function.Function;

public class TestFunction {

	public static void main(String[] args) {
	Function<Integer,Integer> f=n->n*n*n;
	int num=5;
	Integer result=f.apply(num);
	System.out.println("Cube of "+num+" is:"+result);

	}

}
