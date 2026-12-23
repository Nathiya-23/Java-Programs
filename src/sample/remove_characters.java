package string_in_java;

public class remove_characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				StringBuilder sc=new StringBuilder("hello@123");
				for(int i=0;i<sc.length();i++) {
					char ch=sc.charAt(i);
					if(!Character.isLetter(ch)) {
						sc.deleteCharAt(i);
						i--;
					}
					
				}
				System.out.print(sc);

			}

}