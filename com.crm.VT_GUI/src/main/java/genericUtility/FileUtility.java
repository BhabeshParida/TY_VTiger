package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


public class FileUtility {
	/**
	 * This method is used to fetch the data from properties file
	 * @param key
	 * @return
	 * @throws IOException 
	 */
	public  String getDataFromProperties(String key) throws IOException {
		FileInputStream fis=new FileInputStream(IPathUtility.propertiesPath);
		Properties p=new Properties();
		p.load(fis);
		return p.getProperty(key);

	}
	/**
	 * This method is used to fetch the data from a JSON file
	 * @param key
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws ParseException
	 */
	public String getDataFromJson(String key) throws FileNotFoundException, IOException, ParseException {
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader(IPathJson.jsonPath));
		JSONObject jo=(JSONObject)obj;
		return jo.get(key).toString();
		
	}

}
