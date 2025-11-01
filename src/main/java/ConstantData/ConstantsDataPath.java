package ConstantData;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ConstantsDataPath {

	public final static String PROFILEPATH = "src\\main\\java\\Global.properties";
	static String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
	 public static final  String EXTENTREPORTPATH="Reports\\ExtentReports"+timestamp+".html";
	    public static final String SCREENSHOTPATH="E:\\eclipse\\Qkart\\ScreenShots\\"+Math.random()+"abc.jpeg";
	    
}
