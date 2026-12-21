package string_in_java;

public class search_for_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "hello";
        char ch='e';
        boolean fount=false;
        for(int i=0;i<s.length();i++) {
        	if(s.charAt(i)==ch) {
        		fount=true;
        	}
        }
        if(fount) {
        System.out.print("found");
        }
        else {
        	System.out.println("not found");
        }
	}

}
