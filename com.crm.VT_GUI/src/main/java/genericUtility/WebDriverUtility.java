package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class WebDriverUtility {
//	maximize browser
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
//	access to application
	public void accessApplication(WebDriver driver, String url) {
		driver.get(url);
	}
//	wait for specified time
	public void implicitWait(WebDriver driver, int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
//	refresh web page
	public void refreshWebpage(WebDriver driver) {
		driver.navigate().refresh();
	}
//	close browser
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}

	public void selectOptionByValue(WebElement dropdownEle, String value) {
		Select sel=new Select(dropdownEle);
		sel.selectByValue(value);
	}
	public void selectOptionByIndex(WebElement dropElement, int index) {
		Select sel=new Select(dropElement);
		sel.selectByIndex(index);
	}
	public void mouseHovering(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void rightClick(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.contextClick(element).perform();
	}
	public void scrollWebPage(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.scrollToElement(element).perform();
	}
	public void acceptAlert(WebDriver driver) {
		Alert al=driver.switchTo().alert();
		al.accept();
	}
	public void cancelAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	public void switchToFrameUsingIndex(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}
	public void switchToFrameUsingNameOrId(WebDriver driver, String nameOrId) {
		driver.switchTo().frame(nameOrId);
	}
	public void switchToAnotherTab(WebDriver driver) {
		String pid=driver.getWindowHandle();
		Set<String> allids=driver.getWindowHandles();
		for(String id:allids) {
			if(!id.equals(pid)) {
				driver.switchTo().window(id);
			}
		}
	}
	public void takesScreenshotOfWebPage(WebDriver driver, String fileName) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File scr=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(".//Screenshots//"+fileName+".jpg");
		Files.copy(scr, dest);
	}
	
}
