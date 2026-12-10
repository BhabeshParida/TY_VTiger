package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(name="user_name") private WebElement nameTF; 
	@FindBy(name="user_password") private WebElement pwdTF;
	@FindBy(id="submitButton") private WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getnameTF() {
		return nameTF;
	}
	public WebElement getpwdTF() {
		return pwdTF;
	}
	public WebElement getloginBtn() {
		return loginBtn;
	}
	
	public void loginToApplication(String username,String password) {
		getnameTF().sendKeys(username);
		getpwdTF().sendKeys(password);
		getloginBtn().click();
	}
	
	

}
