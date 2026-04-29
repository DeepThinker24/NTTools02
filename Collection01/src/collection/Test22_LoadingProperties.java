package collection;

import java.io.FileReader;
import java.util.Properties;

public class Test22_LoadingProperties {
	public static void main(String[] args) {
		Properties prop = new Properties();
		try {
			prop.load(new FileReader("empdata.properties"));
			String name = prop.getProperty("name");
			System.out.println(name);
			String age = prop.getProperty("Age");
			System.out.println(age);
			String adds = prop.getProperty("Address");
			System.out.println(adds);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
