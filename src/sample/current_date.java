package date_time_formate;
import java.time.*;
import java.time.format.*;

public class current_date {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println(date.format(f));
		
		

	}

}
