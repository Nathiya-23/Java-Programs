package one_dimensional_array;
import java.util.*;

public class remove_dublicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		int n=5;
      
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
		for (int i=0;i<n;i++) {
			for (int j=i+1;j<n;j++) {
				if (arr[i]==arr[j]) {
					for(int k=j;k<n-1;k++) {
						arr[k]=arr[k+1];
						
						
					}
					n--;
					j--;
				}
			}
		}
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		

	}

}
