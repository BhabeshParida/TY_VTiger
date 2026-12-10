package practive.datadriventesting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


public class ReadDataFromJsonTest {
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		JSONParser parser=new JSONParser();  //We create a JSONParser object because we need its parse() method to read and parse JSON data.
		Object obj=parser.parse(new FileReader("D:\\TekPyramid_Selenium\\appCommonData.json"));  //convert json file into java object
		JSONObject jo=(JSONObject)obj;  //downcast to get javaObject to jsonObject
		System.out.println(jo.get("browser"));
		System.out.println(jo.get("url"));
		System.out.println(jo.get("username"));
		System.out.println(jo.get("password"));
		System.out.println(jo.get("timeout"));
		
		
	}

}
