package regular_expression;

public class string_palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="madam";
		String result="";
		for (int i=str.length()-1;i>=0;i--) {  
			char ch=str.charAt(i);
			result+=ch;
		}
		if (result.equals(str)) {
			System.out.print("palindrome");
			
		}else {
			System.out.print("not a palindrome");
		}

	}

}
