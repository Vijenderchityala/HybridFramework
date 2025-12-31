package base;

import actiondriver.ActionDriver;
import driverManager.DriverFactory;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.ConfigReader;
import utils.ExtentManager;
import utils.LoggerManager;

import java.io.FileInputStream;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import static driverManager.DriverFactory.getActionDriver;
import static driverManager.DriverFactory.getDriver;

public class BaseTest {

//protected static WebDriver driver;

//protected static ActionDriver actionDriver;

    protected static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
    protected static ThreadLocal<ActionDriver> actionDriver=new ThreadLocal<>();
    private static Properties prop;

public static final Logger logger= LoggerManager.getLogger(BaseTest.class);

@BeforeSuite
public void loadConfig(){
    try{

        FileInputStream fis= new FileInputStream("src/test/resources/config.properties");
        prop=new Properties();
        prop.load(fis);
        //ExtentManager.getReporter();-- This has been implemented in Listener
    }catch (Exception e){
        e.printStackTrace();
    }
}

@BeforeMethod
public synchronized void setup(){
     DriverFactory.launchBrowser();
    staticwait(2);
    if(actionDriver.get()==null){
        //actionDriver=new ActionDriver(driver);
        actionDriver.set(new ActionDriver(getDriver()));
        logger.info("action driver instance created for thread:"+Thread.currentThread().getName());
        logger.error("Error text");
        logger.warn("warning text");
        logger.fatal("Fatal text");
        logger.trace("trace text");
    }
}

@AfterMethod
         public synchronized void tearDown() {
    if (getDriver()!= null) {
        getDriver().quit();
    }
    System.out.println("Webdriver instance closed");
    //driver=null;
    //actionDriver=null;
    driver.remove();
    actionDriver.remove();
    //ExtentManager.endTest();--This has been implemented in Listener
}

    public static String getProperty(String key){
        return prop.getProperty(key);
    }

public void staticwait(int seconds){
    LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
}
}
