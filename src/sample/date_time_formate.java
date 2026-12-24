package date_time_formate;
import java.time.*;
import java.time.format.*;



public class date_time_formate {

	public static void main(String[] args) {
	
				LocalDateTime dt=LocalDateTime.now();
				DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss a");
				System.out.println(dt.format(f));
				
				
				

			}
}
