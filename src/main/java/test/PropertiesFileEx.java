package test;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesFileEx {

	public static void main(String[] args) {
		Properties props = new Properties();
		
		try (FileInputStream fis = new FileInputStream("C:\\_dev1\\workspace\\0828MVC\\src\\main\\java\\test\\example.properties")){
			props.load(fis);
			System.out.println("Loaded from file");
			System.out.println("DB Host: " + props.getProperty("db.host"));
			System.out.println("DB Host: "+ props.getProperty("db.port"));
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
