package practive.datadriventesting;

import org.testng.annotations.Test;

public class TimeoutExample {
	
	@Test(timeOut = 2000)
	public void testLogin() throws InterruptedException {
	    Thread.sleep(2001); //make waiting for more that specified time
	    System.out.println("Login Successful");
	}
	@Test
	public void testhomepage() {
		System.out.println("Home Page");
	}

}
