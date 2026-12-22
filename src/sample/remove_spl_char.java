package regular_expression;

public class remove_spl_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String s="hello@123#!";
        String result=s.replaceAll("[^a-zA-Z0-9]+","");
        System.out.print(result);
	}

}