package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extendReport {

	public static ExtentReports extentReports;
	
	/* This method is used to create the extent report and save to folder  */
public static ExtentReports getReportInstance(){
    String timestamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		
		if(extentReports== null){
			ExtentSparkReporter htmlReporter=new ExtentSparkReporter(System.getProperty("user.dir")+"\\result\\Extend"+"_"+timestamp+".html");
			extentReports=new ExtentReports();
			extentReports.attachReporter(htmlReporter);
		}
		
		return extentReports;
}
	
}
