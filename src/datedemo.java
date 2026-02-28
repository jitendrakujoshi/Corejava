import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class datedemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 LocalDate date = LocalDate.now();
	        LocalTime time = LocalTime.now();
	        LocalDateTime dateTime = LocalDateTime.now();

	        System.out.println("Current Date: " + date);
	        System.out.println("Current Time: " + time);
	        System.out.println("Current Date & Time: " + dateTime);
		 Date d=new Date();
		 System.out.println(d.toString());
		
		 DateTimeFormatter format =
	                DateTimeFormatter.ofPattern("dd/MM/yyyy");

	        System.out.println(date.format(format));
	        
	        
	        
	        
	        
	        
	        Calendar cal = Calendar.getInstance();

	        int day = cal.get(Calendar.DAY_OF_MONTH);
	        int month = cal.get(Calendar.MONTH) + 1; // +1 very important
	        int year = cal.get(Calendar.YEAR);

	        System.out.println(day + "/" + month + "/" + year);
		

	}

}
