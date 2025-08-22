package resources;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static Properties properties = new Properties(); // store key-value pair.

	static {
		try {
			
			FileInputStream input  = new FileInputStream("src/test/java/reources/global.properties");
			properties.load(input);
		}
			catch(IOException e)
			{
				e.printStackTrace();
				
			}
			
	}
public static String get(String key)
{
    return properties.getProperty(key);
}
}


