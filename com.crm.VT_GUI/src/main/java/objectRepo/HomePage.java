package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class HomePage {
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']") private WebElement accountIcon;
	@FindBy(linkText ="Sign Out") private WebElement signoutOpt;
	@FindBy(linkText = "Organizations") private WebElement organizationsMenu;
	@FindBy(linkText="Contacts") private WebElement contactsMenu;
	@FindBy(linkText = "Leads") private WebElement leadsMenu;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getaccountIcon() {
		return accountIcon;
	}
	public WebElement getsignoutOpt() {
		return signoutOpt;
	}
	public WebElement getorganizationsMenu() {
		return organizationsMenu;
	}
	public WebElement getcontactsMenu() {
		return contactsMenu;
	}
	public WebElement getleadsMenu() {
		return leadsMenu;
	}
	
//	public void clickonaccountIcon() {
//		getaccountIcon().click();
//	}
//	public void clickonsignoutOpt() {
//		getsignoutOpt().click();
//	}
	public void logoutOperation(WebDriver driver) {
		WebDriverUtility  wUtil=new WebDriverUtility();
		wUtil.mouseHovering(driver, getaccountIcon());
		getsignoutOpt().click();
	}
	public void clickonorganizationsMenu() {
		getorganizationsMenu().click();
	}
	public void clickoncontactsMenu() {
		getcontactsMenu().click();
	}
	public void clickonleadsMenu() {
		getleadsMenu().click();
	}
	
}
