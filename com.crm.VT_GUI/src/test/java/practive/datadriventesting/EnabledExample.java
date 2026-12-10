package practive.datadriventesting;

import org.testng.annotations.Test;

public class EnabledExample {
	@Test
	public void login() {
	    System.out.println("Login");
	}

	@Test(enabled = false)
	public void payment() {
	    System.out.println("Payment");
	}

	@Test
	public void logout() {
	    System.out.println("Logout");
	}
}
