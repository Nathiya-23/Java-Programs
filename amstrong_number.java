package digit_extraction;

public class amstrong_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=153;
		int temp=n;
		int sum=0;
		while(n!=0) {
			int digit=n%10;
			sum+=digit*digit*digit;
			n=n/10;
		}
		if(sum==temp) {
			System.out.println("amstrong");
		}
		else {
			System.out.print(" not amstrong");
			
		}

	}

}
