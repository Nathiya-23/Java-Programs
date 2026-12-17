package loops_sample;

public class triangle_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<4;i++) {
			for(int j=1;j<=4-i;j++) {
				System.out.print(" ");
			}
			System.out.print("*");
			if(i>1) {
				for(int k=1;k<=2*i-3;k++) {
					System.out.print(" ");
				}
				System.out.print("*");
				
			}

			System.out.println();
			
		}
		for (int i=1;i<=7;i++) {
			System.out.print("*");
		}

	}

}
