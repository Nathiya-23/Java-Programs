package sample;
import java.util.*;
public class date {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String[] arr = s.split("/");

        int d = Integer.parseInt(arr[0]);
        int m = Integer.parseInt(arr[1]);
        int y = Integer.parseInt(arr[2]);

        int days = 31;

        if (m == 2) {
            if (y % 400 == 0 || (y % 4 == 0 && y % 100 != 0))
                days = 29;
            else
                days = 28;
        }
        else if (m == 4 || m == 6 || m == 9 || m == 11)
            days = 30;

        if (m >= 1 && m <= 12 && d >= 1 && d <= days && y > 0)
            System.out.println("Valid Date");
        else
            System.out.println("Invalid Date");
    }
}

