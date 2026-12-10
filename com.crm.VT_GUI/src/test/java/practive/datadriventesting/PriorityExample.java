package practive.datadriventesting;

import org.testng.annotations.Test;

public class PriorityExample {
	@Test(priority = 'a')
	public void logout() {
		System.out.println("logout");
	}
	@Test(priority = 'A')
	public void login() {
		System.out.println("login");
	}
	@Test(priority = 'A')
	public void homepage() {
		System.out.println("homepage");
	}

}
