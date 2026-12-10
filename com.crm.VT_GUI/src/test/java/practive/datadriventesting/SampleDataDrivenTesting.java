package practive.datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SampleDataDrivenTesting {
	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("D:\\TekPyramid_Selenium\\commondata.properties");
		Properties p=new Properties();
		p.load(fis);
		System.out.println(p.getProperty("password")); //case sensitive
		
		
		
		
	}

}
