package arrays;

public class MinMaxArray {

	public static void main(String[] args) {
		int[] num = { 20, 30, 1, 45, 99, 54 };
		int min = num[0];
		int max = num[0];
		for (int n : num) {
			if (n < min) {
				min = n;
			} else if (n > max) {
				max = n;
			}

		}
		System.out.println("Minum Number is:" + min);
		System.out.println("Maximum Number is:" + max);

	}

}
