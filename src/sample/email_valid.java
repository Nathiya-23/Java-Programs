package regular_expression;

import java.util.Scanner;

public class email_valid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the email");
		String email=sc.nextLine();
		if(email.matches("[A-za-z0-9._%+-]+@[a-z]+\\.[a-z]{3,}")) {
			System.out.println("valid ");
			
		}else {
			System.out.println("invalid");
		}

	}

}
