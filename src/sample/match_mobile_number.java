package regular_expression;
import java.util.*;

public class match_mobile_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the mobile");
		String mobile=sc.nextLine();
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("valid ");
			
		}else {
			System.out.println("invalid");
		}
		

	}

}
