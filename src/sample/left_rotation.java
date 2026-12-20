package one_dimensional_array;
import java.util.*;
public class left_rotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]=new int [6];
		int n=6;
		for (int i=0;i<n;i++) {
			arr[i] = sc.nextInt(); 
			
		}
		int k=2;
		for (int r=1;r<=k;r++) {
			int first=arr[0];
	        for (int i = 0; i < n - 1; i++) {
	        	arr[i] = arr[i + 1];
	        }

	        arr[n - 1] = first;
	    }

	    System.out.println("Left rotated array:");

	    for (int i = 0; i < n; i++) {
	            System.out.print(arr[i] + " ");
		
		}
		 

	}

}
