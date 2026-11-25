package arrays;

public class ArrySumAvg {

	public static void main(String[] args) {
		int [] marks= {99,98,97,96,99,93};
		int sum=0;
		int avg=0;
		for(int m:marks) {
			sum=sum+m;
		}
         avg=sum/marks.length;
         System.out.println("Sum of the marks:"+sum);
         System.out.println("Avg of the marks:"+avg);
	}

}
