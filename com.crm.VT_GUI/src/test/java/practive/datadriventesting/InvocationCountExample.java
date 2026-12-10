package practive.datadriventesting;

import org.testng.annotations.Test;

public class InvocationCountExample {
	@Test(invocationCount = 3)
	public void login() {
	    System.out.println("Login Test");
	}

}
