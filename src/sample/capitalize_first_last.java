package string_in_java;

public class capitalize_first_last {

	public static void main(String[] args) {
				// TODO Auto-generated method stub
		       StringBuilder sc=new StringBuilder("hello world");
		       String arr[]=sc.toString().split(" ");
		       int start=0;
		       for(int i=0;i<arr.length;i++) {
		    	   String s=arr[i];
		    	   for(int j=0;j<s.length();j++) {
		    		   char ch=s.charAt(j);
		    		   if(j==0||j==s.length()-1) {
		    			   if(Character.isLowerCase(ch)) {
		    				   ch=Character.toUpperCase(ch);
		    				   sc.setCharAt(start+j, ch);
		    				   
		    			   }
		    		   }
		    	   }
		    	   start+=s.length()+1;
		       }
		       System.out.println(sc);
			}

		}
