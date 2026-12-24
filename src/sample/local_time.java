package date_time_formate;
import java.time.*;
import java.time.format.*;
public class local_time {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalTime time=LocalTime.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("HH:mm:ss a");// given normal time you wants("hh:mm:ss")
		System.out.print(time.format(f));

	}

}
