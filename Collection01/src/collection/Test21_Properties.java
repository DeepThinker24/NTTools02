package collection;

import java.io.FileWriter;
import java.util.Properties;

public class Test21_Properties {
	public static void main(String[] args) {
		Properties prop = new Properties();
		prop.put("name", "Deepak");
		prop.put("Age", "23");
		prop.put("Address", "Bangalore");
		System.out.println(prop.size());
		System.out.println(prop);
		System.out.println();
		try {
			prop.store(new FileWriter("StudentData.properties"), "StudentData");
			prop.store(new FileWriter("empdata.properties"), "Employee Data");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
