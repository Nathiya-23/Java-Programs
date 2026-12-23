package string_in_java;
import java.util.*;

public class pongram_in_string {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println(" enter a sentence");
		String s =sc.nextLine();
		s=s.toLowerCase();
		boolean panagram=true;
		for(char ch='a';ch<='z';ch++) {
			if(s.indexOf(ch)==-1) {
				panagram=false;
				break;
				
				
			}
		}
		if(panagram) {
			System.out.println("Pangram");
		}
		else {
			System.out.println(" not Pangram");
		}
	}
}
