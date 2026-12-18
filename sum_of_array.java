package one_dimensional_array;
import java.util.*;

public class sum_of_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] a=new int[5];
		int sum=0;
		for(int i=0;i<5;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++) {
			sum+=a[i];
		}
		System.out.print(sum);
		

	}

}