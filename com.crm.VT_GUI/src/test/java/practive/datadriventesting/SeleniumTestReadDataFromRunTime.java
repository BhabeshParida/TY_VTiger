//package practive.datadriventesting;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Properties;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.Test;
//
//public class SeleniumTestReadDataFromRunTime {
//	@Test
//	public void seleniumTest() throws IOException {
//		/*
//		 * FileInputStream fis=new
//		 * FileInputStream("D:\\TekPyramid_Selenium\\commondata.properties"); Properties
//		 * p=new Properties(); p.load(fis);
//		 */
//		
//		
////		System.out.println(p.getProperty("browser"));
//		
////		String BROWSER=
////		String URL=
////		String USERNAME=
////		String PASSWORD=
//		WebDriver driver=null;
//		
//		if(BROWSER.equalsIgnoreCase("chrome"))
//			driver=new ChromeDriver();
//		else if(BROWSER.equalsIgnoreCase("edge"))
//			driver=new EdgeDriver();
//		else if(BROWSER.equalsIgnoreCase("firefox"))
//			driver=new FirefoxDriver();
//		else
//			driver=new ChromeDriver();
//		
//		
////		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get(URL);
//		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
//		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
//		driver.findElement(By.id("submitButton")).click();
//		driver.findElement(By.linkText("Organizations")).click();
//		driver.quit();
//	}
//	
//
//}
