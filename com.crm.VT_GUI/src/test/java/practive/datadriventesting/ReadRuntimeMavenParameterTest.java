package practive.datadriventesting;

import org.testng.annotations.Test;

public class ReadRuntimeMavenParameterTest {
	@Test
	public void runtimeParameterTest() {
		String url=System.getProperty("url");
		String browser=System.getProperty("browser");
		String un=System.getProperty("un");
		String pwd=System.getProperty("pwd");
		
		System.out.println("Data: "+url);
		System.out.println("Browser: "+browser);
		System.out.println("UserName: "+un);
		System.out.println("Password: "+pwd);
	}

}
