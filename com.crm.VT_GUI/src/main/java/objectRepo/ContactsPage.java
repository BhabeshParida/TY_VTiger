package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
	@FindBy(xpath = "//img[@title='Create Contact...']") private WebElement createContacts;
	@FindBy(xpath = "//input[@class='txtBox']") private WebElement searchForTF;
	@FindBy(xpath = "//input[@value=' Search Now ' and @name='submit']") private WebElement searchNowBtn;
	
	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getcreateContacts() {
		return createContacts;
	}
	public WebElement getsearchForTF() {
		return searchForTF;
	}
	public WebElement getsearchNowBtn() {
		return searchNowBtn;
	}
	
	public void clickOnCreateConstacts() {
		getcreateContacts().click();
	}
	public void searchOrg(String TC_ID) {
		getsearchForTF().sendKeys(TC_ID);
	}
	public void clickOnSearchBtn() {
		getsearchNowBtn().click();
	}

}
