package practive.datadriventesting;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDateTest {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/datePick?sublist=0");
		
		Calendar cal=Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, 10);
		Date date=cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
		String datestamp=sdf.format(date);
		System.out.println(datestamp);
		
		
		
		
		driver.findElement(By.xpath("//input[@placeholder='Select A Date']")).sendKeys(datestamp);
	}

}
