package one_dimensional_array;

import java.util.Scanner;

public class right_rotation {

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
			int last=arr[n-1];
	        for (int i = n-1; i < 0; i--) {
	        	arr[i] = arr[i + 1];
	        }

	        arr[0] = last;
	    }

	    System.out.println("right rotated array:");

	    for (int i = 0; i < n; i++) {
	            System.out.print(arr[i] + " ");
		
		}
		 

	}

}
