package listeners;

import driverManager.DriverFactory;
import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;
import utils.ExtentManager;
import utils.RetryAnalyzer;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class TestListener implements ITestListener, IAnnotationTransformer {

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod){
    annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName=result.getMethod().getMethodName();
        ExtentManager.logStepWithScreenshot(DriverFactory.getDriver(),"Test passed successfully","Test End: "+testName+ "-Test passed");

    }


    //triggered when test starts
    @Override
    public void onTestStart(ITestResult result) {
    String testName=result.getMethod().getMethodName();
    //start logging in extent report
        ExtentManager.startTest(testName);
        ExtentManager.logStep("Test started:"+testName);
    }


    @Override
    public void onTestFailure(ITestResult result) {
        String testName=result.getMethod().getMethodName();
       String failuremessage= result.getThrowable().getMessage();
       ExtentManager.logStep(failuremessage);
        ExtentManager.logFailure(DriverFactory.getDriver(),"Test Failed","Test End: "+testName+ "-Test Failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName=result.getMethod().getMethodName();
        ExtentManager.logSkip("Test skipped:"+testName);
    }

    //this will triger when suite starts
    @Override
    public void onStart(ITestContext context) {
       ExtentManager.getReporter();
    }

    //triggered when suite ends
    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.endTest();
    }



}
