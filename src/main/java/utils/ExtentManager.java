package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


public class ExtentManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test =new ThreadLocal<>();
    private static Map<Long, WebDriver> driverMap=new HashMap<>();

    //initialize extent report
    public static synchronized ExtentReports getReporter(){
        if(extent==null){
           String reportPath=System.getProperty("user.dir")+"/src/test/resources/ExtentReport/ExtentReport.html";
            ExtentSparkReporter spark=new ExtentSparkReporter(reportPath);
            spark.config().setReportName("Automation Test Report");
            spark.config().setDocumentTitle("OrangeHRM Report");
            spark.config().setTheme(Theme.DARK);

            extent=new ExtentReports();
            extent.attachReporter(spark);
            //addin system info
            extent.setSystemInfo("Operating System",System.getProperty("os.name"));
            extent.setSystemInfo("Java version",System.getProperty("java.version"));
            extent.setSystemInfo("User Name",System.getProperty("user.name"));
        }
        return extent;
    }

    //start the test
    public static synchronized ExtentTest startTest(String testName){
       ExtentTest extentTest= getReporter().createTest(testName);
       test.set(extentTest);
       return extentTest;
    }

    //end a test
    public static synchronized void endTest(){
        getReporter().flush();
    }

    //get current thread's test
public static synchronized ExtentTest getTest(){
        return test.get();
}

//method to get name of current test
    public static String getTestName(){
    ExtentTest currentTest=getTest();
    if(currentTest!=null){
       return currentTest.getModel().getName();
    }else{
        return "No test is currently active for this thread";
    }
    }

    //log a step
    public static void logStep(String logMessage){
        getTest().info(logMessage);
    }

    //log a step with ss validation
    public static void logStepWithScreenshot(WebDriver driver,String logMessage,String screenshotMessage){
        getTest().pass(logMessage);
        attachScreenshot(driver,screenshotMessage);
    }

    //log failure
    public static void logFailure(WebDriver driver,String logMessage,String screenshotMessage){
        String colorMessage = String.format("<span style='color:red;'>%s</span>", logMessage);
        getTest().fail(colorMessage);
        //screenshot method
        attachScreenshot(driver,screenshotMessage);
    }

    //log a skip
    public static void logSkip(String logMessage){
        String colorMessage = String.format("<span style='color:orange;'>%s</span>", logMessage);
        getTest().skip(colorMessage);
    }

    //take screenshot with date&time in file
    public static synchronized String takeScreenshot(WebDriver driver,String screenshotName){
        TakesScreenshot ts= (TakesScreenshot) driver;
        File src=ts.getScreenshotAs(OutputType.FILE);
        //format date & time for filename
         String timeStamp= new SimpleDateFormat("YYYY-MM-DD_HH-mm-ss").format(new Date());
         //save ss to file
        String destPath=System.getProperty("user.dir")+"/src/test/resources/ExtentReport/screenshots/"+screenshotName+"_"+timeStamp+".png";
        File finalPath=new File(destPath);
        try {
            FileUtils.copyFile(src,finalPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
        //convert ss to base64 for embedding in report
        String base64Format=convertToBase64(src);
        return base64Format;
    }

    //convert ss tobase64 format
    public static String convertToBase64(File screenshotFile){
        String base64Format="";
        //read file content into byte array
        byte[] fileContent= null;
        try {
            fileContent = FileUtils.readFileToByteArray(screenshotFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //convert array to base64 strin
        return base64Format= Base64.getEncoder().encodeToString(fileContent);

    }

    //attach ss to report using base64
    public static synchronized void attachScreenshot(WebDriver driver,String message){
        try {
            String screenshotBase64=takeScreenshot(driver,getTestName());
            getTest().info(message,com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
        } catch (Exception e) {
            getTest().fail("Failed to attach screenshot:"+message);
            e.printStackTrace();
        }

    }

    //register webdriver for current thread
    public static void  registerDriver(WebDriver driver){
        driverMap.put(Thread.currentThread().getId(),driver);
    }

}
