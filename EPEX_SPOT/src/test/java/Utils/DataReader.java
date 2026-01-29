package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DataReader {
	
	Properties prop;
	FileInputStream fs;
	String filepath="Data//config.properties";
	
	public DataReader() throws IOException {
		prop=new Properties();
		fs=new FileInputStream(filepath);
		prop.load(fs);
	}
public String getUrl() {
	String url=prop.getProperty("url");
	return url;
	
}


}
