package practive.datadriventesting;

import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

public class BeforeGroupsAnnEx {
	@BeforeGroups("reg")
	public void beforeSmoke() {
	    System.out.println("Before Smoke Group");
	}

	@Test(groups = "sanity")
	public void login() {
	    System.out.println("Login");
	}
	

	@Test(groups = "reg")
	public void homepage() {
	    System.out.println("Homepage");
	}
	

	@Test(groups = "smoke")
	public void logout() {
	    System.out.println("Logout");
	}

}
