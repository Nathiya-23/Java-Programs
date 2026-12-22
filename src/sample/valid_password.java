package regular_expression;

import java.util.Scanner;

public class valid_password {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the password");
		String mobile=sc.nextLine();
		if(mobile.matches("@[A-za-z0-9._%+-]{1,}")) {
			System.out.println("valid ");
			
		}else {
			System.out.println("invalid");
		}
		

	}

}
