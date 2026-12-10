package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class CreatingNewOrganixations {
	@FindBy(xpath = "//input[@name='accountname']") private WebElement OrgName;
	@FindBy(name = "website") private WebElement Website;
	@FindBy(id="phone") private WebElement phone;
	@FindBy(name = "industry") private WebElement Industry;
	@FindBy(name = "accounttype") private WebElement Type;
	@FindBy(name = "employees") private WebElement Employees;
	@FindBy(xpath = "//input[@value='T']")private WebElement AssgnTo;
	@FindBy(xpath = "//input[@value='  Save  ']") private WebElement saveBtn;
	@FindBy(xpath = "//input[@value='Cancel  ']")private WebElement cancelBtn;
	@FindBy(name = "rating")private WebElement rating;
	@FindBy(id = "email1") private WebElement email;
	
	public CreatingNewOrganixations(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getOrgName() {
		return OrgName;
	}
	public WebElement getWebsite() {
		return Website;
	}
	public WebElement getphone() {
		return phone;
		
	}
	public WebElement getIndustry() {
		return Industry;
	}
	public WebElement getType() {
		return Type;
	}
	public WebElement getAssgnTo() {
		return AssgnTo;
	}
	public WebElement getsaveBtn() {
		return saveBtn;
	}
	public WebElement getEmployees() {
		return Employees;
	}
	public WebElement getcancelBtn() {
		return cancelBtn;
	}
	public WebElement getrating() {
		return rating;
	}
	public WebElement getemail() {
		return email;
	}
	

	public void creatingNewOrganizations(String OrgName, String phone, String Email, String Industry) {
		getOrgName().sendKeys(OrgName);
		getphone().sendKeys(phone);
		getemail().sendKeys(Email);
		WebDriverUtility wUtil=new WebDriverUtility();
		wUtil.selectOptionByValue(getIndustry(), Industry);
	}
	public void creatingNewOrganizations(String OrgName, String employees, String assignedTo) {
		getOrgName().sendKeys(OrgName);
		getEmployees().sendKeys(employees);
		getAssgnTo().click();
	}
	public void creatingNewOrganizations(String OrgName, String type) {
		getOrgName().sendKeys(OrgName);
		WebDriverUtility wUtil=new WebDriverUtility();
		wUtil.selectOptionByValue(getType(), type);
	}
	
	
}
