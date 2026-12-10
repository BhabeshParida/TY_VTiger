package practive.datadriventesting;

import org.testng.annotations.Test;

public class DependsOnMethodsExample {
	@Test(priority = 3)
	public void infant() {
		System.out.println("infant");
	}
	
	@Test(priority = 5, dependsOnMethods = "infant")
	public void child() {
		System.out.println("child");
	}
	
	@Test(priority = 2, dependsOnMethods = "infant")
	public void adult() {
		System.out.println("adult");
	}

}
