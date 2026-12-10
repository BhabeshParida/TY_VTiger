package genericUtility;

//import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
//import java.util.Calendar;
//import java.util.Date;
import java.util.Random;

public class JavaUtility {
	/**
	 * This method is used to generate random number
	 * @return
	 */
	 // Generate random number
	public int getRandomNumber(int bound) {
		Random r=new Random();
		int rand=r.nextInt( bound);
		return rand;
	}
//	public String getCalendarDetails(String pattern) {
//		Calendar cal=Calendar.getInstance(); //Mutable objects
//		Date date=cal.getTime(); //Older Date/Time API
//		SimpleDateFormat sdf=new SimpleDateFormat(pattern); //SimpleDateFormat is not thread-safe
//		String timeStame=sdf.format(date);
//		return timeStame;
//	}
	/**
	 * This method is used to generate system date and time
	 * @param pattern
	 * @return
	 */
	public String getSystemDateAndTime(String pattern) {
		DateTimeFormatter format=DateTimeFormatter.ofPattern(pattern); //dd-MM-yyyy HH:mm:ss
		return LocalDateTime.now().format(format);
	}
	
	

}
