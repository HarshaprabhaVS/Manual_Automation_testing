package Utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import ConstantData.ConstantsDataPath;

public class FetchDataFromProperty {
	
	static FileReader reader;
	
	public static Properties readDataFromProperty()
	{
		
		try 
		{
			reader = new FileReader(ConstantsDataPath.PROFILEPATH);
		}
		catch (FileNotFoundException e) 
		{
		}
		Properties prop =new Properties();
		try 
		{
			prop.load(reader);
		} 
		catch (IOException e) 
		{
		}
		return prop;
		
		
		
		
		
		
	}
	

}






//property file, we store the value in key-value pair
//Properties prop =new Properties(); -> properties is a class in java, helps to read and write the data from property file.
//prop.load(reader);   ->  to load the data into property object