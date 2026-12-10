package practive.datadriventesting;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;


public class CreateOrganizationfetchingdataFromJson {
	
	
	public static void main(String [] args) throws IOException, ParseException, InterruptedException { 
	
	JSONParser parser=new JSONParser();  //We create a JSONParser object because we need its parse() method to read and parse JSON data.
	Object obj=parser.parse(new FileReader("D:\\TekPyramid_Selenium\\appCommonData.json"));  
	JSONObject jo=(JSONObject)obj;
	
	String BROWSER=jo.get("browser").toString();
	String URL=jo.get("url").toString();
	String USERNAME=jo.get("username").toString();
	String PASSWORD=jo.get("password").toString();
	
	
	
	WebDriver driver= null;
	if(BROWSER.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();}
	else if(BROWSER.equalsIgnoreCase("edge")) {
		driver=new EdgeDriver();}
	else if(BROWSER.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();}
	else {
		driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(URL);
	driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	driver.findElement(By.id("submitButton")).click();
	driver.findElement(By.linkText("Organizations")).click();
	driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
	
	FileInputStream fiss=new FileInputStream("D:\\TekPyramid_Selenium\\VTestScript.xlsx");
	Workbook wb=WorkbookFactory.create(fiss);
	Sheet sh=wb.getSheet("Org");
	Row r=sh.getRow(1);
	String org=r.getCell(0).toString();
//	String asg=r.getCell(1).toString();
	String ph=r.getCell(2).toString();
	String email=r.getCell(3).toString();
	
	
	Random rd=new Random();
	int rand=rd.nextInt(1000);
	driver.findElement(By.name("accountname")).sendKeys(org+rand);
	driver.findElement(By.xpath("//input[@value='T']")).click();
	driver.findElement(By.id("phone")).sendKeys(ph);
	driver.findElement(By.id("email1")).sendKeys(email);
	driver.findElement(By.xpath("//input[normalize-space(@value)='Save']")).click();
	Thread.sleep(2000);
	
	WebElement adm=driver.findElement(By.xpath("//img[@src=\'themes/softed/images/user.PNG\']"));
	Actions act=new Actions(driver);
	act.moveToElement(adm).click().perform();
	Thread.sleep(2000);
	WebElement signOut=driver.findElement(By.xpath("//a[normalize-space()='Sign Out']"));
	signOut.click();
//	driver.quit();
}

}
