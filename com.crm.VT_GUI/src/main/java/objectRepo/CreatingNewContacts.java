package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class CreatingNewContacts {
	@FindBy(name = "firstname") private WebElement fName;
	@FindBy(name="lastname") private WebElement lName;
	@FindBy(name = "leadsource") private WebElement leadSource;
	@FindBy(id = "title") private WebElement title;
	@FindBy(name = "email") private WebElement email;
	@FindBy(id = "mobile") private WebElement mobile;
//	@FindBy(name = "account_name") private WebElement OrgName;
	@FindBy(xpath = "//input[@name='account_id']/following-sibling::img[@src='themes/softed/images/select.gif']") private WebElement add;
	@FindBy(xpath = "//input[@value='T']") private WebElement AssignedTo;
	@FindBy(name = "birthday") private WebElement birthday;
	@FindBy(id = "department") private WebElement dept;
	@FindBy(name = "support_start_date") private WebElement startDate;
	@FindBy(name = "support_end_date") private WebElement endDate;
	
	
	@FindBy(id = "search_txt") private WebElement searchTF;
	@FindBy(xpath = "//input[@name='search']") private WebElement searchBtn;
	
	public CreatingNewContacts(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getfName() {
		return fName;
	}
	public WebElement getlName() {
		return lName;
	}
	public WebElement getleadSource() {
		return leadSource;
	}
	public WebElement gettitle() {
		return title;
	}
	public WebElement getemail() {
		return email;
	}
	public WebElement getmobile() {
		return mobile;
	}
//	public WebElement getorgName() {
//		return OrgName;
//	}
	public WebElement getadd() {
		return add;
	}
	public WebElement getassignedTo() {
		return AssignedTo;
	}
	public WebElement getbirthday() {
		return birthday;
	}
	public WebElement getdept() {
		return dept;
	}
	public WebElement getstartDate() {
		return startDate;
	}
	public WebElement getendDate() {
		return endDate;
	}
	
	
	public WebElement getsearchTF() {
		return searchTF;
	}
	public WebElement getsearchBtn() {
		return searchBtn;
	}
	
	
	public void creatingNewContacts(String fname, String lname, String leadsrc, String title) {
		getfName().sendKeys(fname);
		getlName().sendKeys(lname);
		WebDriverUtility wUtil=new WebDriverUtility();
		wUtil.selectOptionByValue(getassignedTo(), leadsrc);
		gettitle().sendKeys(title);
	}
	public void creatingNewContacts(String fname, String lname, String email, String mob, String assgnTo) {
		getfName().sendKeys(fname);
		getlName().sendKeys(lname);
		getemail().sendKeys(email);
		getmobile().sendKeys(mob);
		getassignedTo().click();
	}
	public void creatingNewContacts(WebDriver driver,String fname, String lname, String org, String dob, String dept, String stdate, String edate) {
		getfName().sendKeys(fname);
		getlName().sendKeys(lname);
		getadd().click();
		WebDriverUtility wutil=new WebDriverUtility();
		wutil.switchToAnotherTab(driver);
		
		getsearchTF().sendKeys(org);
		getsearchBtn().click();
		
		getbirthday().sendKeys(dob);
		getdept().sendKeys(dept);
		getstartDate().sendKeys(stdate);
		getendDate().sendKeys(edate);
	
		
//		getorgName().sendKeys(null);
		
	}

}
