package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportUtility {
	public static final ExtentReports extentReports= new ExtentReports(); //static instance of extent report that can be shared across application
	public synchronized static ExtentReports createExtentReports()
	{
	ExtentSparkReporter reporter=new ExtentSparkReporter("./extent-reports/extent-reprot.html"); // ./used to get the local path of project from our system
	reporter.config().setReportName("7RMartSupertmarketProject");	//giving name to the report
	extentReports.attachReporter(reporter);			//attaches report from extentSparkReport to extent report
	extentReports.setSystemInfo("Organization","Obsqura");
	extentReports.setSystemInfo("Name","Shabnam");
	extentReports.setSystemInfo("member","IT Quality assurance Tester");  //provides context of the report
	return extentReports;
	
	}
}
