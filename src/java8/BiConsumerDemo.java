package java8;

import java.util.function.BiConsumer;

public class BiConsumerDemo {

	public static void main(String[] args) {
		BiConsumer <Integer,Integer> z=(x,y)->{
			System.out.println("Product:"+(x*y));
		};
		z.accept(8, 7);

	}

}
