package practive.datadriventesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test(singleThreaded = true)
public class SingleThreadedExample 
{

    @Test
    public void login() {
       WebDriver driver=new ChromeDriver();
       driver.get("https://automationexercise.com");
       driver.quit();
    }

    @Test
    public void logout() {
    	 WebDriver driver=new ChromeDriver();
         driver.get("https://automationexercise.com");
         driver.quit();	
    }
}

