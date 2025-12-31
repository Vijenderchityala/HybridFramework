package driverManager;

import actiondriver.ActionDriver;
import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utils.ConfigReader;
import utils.ExtentManager;

import java.time.Duration;



public class DriverFactory extends BaseTest{
    //public static WebDriver driver;

    //private static ActionDriver actionDriver;


    public static synchronized WebDriver launchBrowser(){
       initDriver();
       configureBrowser();
        return getDriver();
    }

public static WebDriver initDriver(){
    String browser= getProperty("browser");
    System.out.println("browser value is: " + browser);
    if(driver.get()==null){
    switch (browser) {
        case "chrome":
            //WebDriverManager.chromedriver().setup();
            //driver=new ChromeDriver();
            driver.set(new ChromeDriver());
            ExtentManager.registerDriver(getDriver());
            logger.info("Chrome browser instance created");
            break;
        case "edge":
            //WebDriverManager.edgedriver().setup();
            //driver=new EdgeDriver();
            driver.set(new EdgeDriver());
            ExtentManager.registerDriver(getDriver());
            break;
        default:
            throw new RuntimeException("Unsupported browser:" + browser);
     }
    }
    return driver.get();
}

public static void configureBrowser(){

    int implicitwait=Integer.parseInt(getProperty("implicitwait"));
    getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitwait));
    getDriver().get(getProperty("url"));
    getDriver().manage().window().maximize();
}

/*public static synchronized WebDriver getDriver(){
    return driver.get();
}*/

    public static synchronized WebDriver getDriver(){
        if(driver.get()==null){
            System.out.println("webdriver is not instialized");
            throw new IllegalStateException("webdriver is not instialized");
        }
    return driver.get();
    }

    public static synchronized ActionDriver getActionDriver(){
        if(actionDriver.get()==null){
            System.out.println("actiondriver is not instialized");
            throw new IllegalStateException("actiondriver is not instialized");
        }
        return actionDriver.get();
    }


}
