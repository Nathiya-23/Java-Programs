package string_in_java;

public class string_immutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String str="programming";
		//str=str.concat(" World");
		//System.out.println(str.length());//length of word
		//System.out.println(str.charAt(3));//use this what letter i want that's y i use
		//System.out.println(str.substring(3));//use half of sentences i want that's y use
		//System.out.println(str.substring(0,7));//(note this)values
		//System.out.println(str.indexOf('g'));//to find the character that's y  use
		String str= "java,python,c,sql";
		String arr[]=str.split(",");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

}
