package practive.datadriventesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Practice1 {
		
		@FindBy(name = "user_name") private WebElement usernameTF;
		public Practice1(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		public WebElement getUserName() {
			return usernameTF;
		}
		
		public void Demo() {
			
			getUserName().sendKeys("Admin");
		}

}
