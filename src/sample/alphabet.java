package sample;
import java.util.*;
public class alphabet {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        char ch=sc.next().charAt(0);
	         if (!((ch >= 'A' && ch <= 'Z') ||
	                  (ch >= 'a' && ch <= 'z'))) {
	        	   System.out.println("alphabet");
	        } else {
	            System.out.println(" non-alphabet ");
	        }
	    }
	}


