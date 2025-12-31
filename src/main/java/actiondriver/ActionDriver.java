package actiondriver;

import base.BaseTest;
import driverManager.DriverFactory;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.builder.api.LoggableComponentBuilder;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.ExtentManager;

import java.time.Duration;

public class ActionDriver {

    private WebDriver driver;
    private WebDriverWait wait;

    public static final Logger logger = BaseTest.logger;

    public ActionDriver(WebDriver driver) {
        this.driver = driver;
        int explicitwait = Integer.parseInt(BaseTest.getProperty("explicitwait"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitwait));
    }

    public void waitForElementToBeClickable(By by) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(by));
        } catch (Exception e) {
            logger.error("element is not clickable " + e.getMessage());
        }
    }

    public void waitForElementToBevisible(By by) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (Exception e) {
            System.out.println("element is not visible " + e.getMessage());
        }
    }

    public void click(By by) {
        String elementDescription=getElementDescription(by);
        try {
            waitForElementToBeClickable(by);

            ExtentManager.logStep("Clicked on element:"+elementDescription);
            driver.findElement(by).click();
            logger.info("CLicked on element-->"+elementDescription);
        } catch (Exception e) {
            ExtentManager.logFailure(DriverFactory.getDriver(),"Unable to click on element:",elementDescription+"_unable to click");
            System.out.println("unable to click on element " + e.getMessage());
        }
    }

    public void enterText(By by, String value) {
        try {
            waitForElementToBevisible(by);
            driver.findElement(by).clear();
            driver.findElement(by).sendKeys(value);
            logger.info("Entered text on " + getElementDescription(by) + "-->" + value);
        } catch (Exception e) {
            System.out.println("Unable to enter text in input field" + e.getMessage());
        }
    }

    public String getText(By by) {
        try {
            waitForElementToBevisible(by);
            return driver.findElement(by).getText();
        } catch (Exception e) {
            System.out.println("unable to get Text" + e.getMessage());
        }
        return null;
    }

    public boolean compareText(By by, String expectedText) {
        try {
            waitForElementToBevisible(by);
            String actualText = driver.findElement(by).getText();
            if (actualText.equalsIgnoreCase(expectedText)) {
                ExtentManager.logStepWithScreenshot(DriverFactory.getDriver(),"Comparison successful",actualText+ " equals "+expectedText);
                logger.info(actualText + " equals " + expectedText);
                return true;
            } else {
                ExtentManager.logFailure(DriverFactory.getDriver(),"Comparison Failed!",actualText+ " is not equalTo "+expectedText);
                System.out.println(actualText + "doesnot match with " + expectedText);
                return false;
            }
        } catch (Exception e) {
            logger.error("Text comparision failed " + e.getMessage());
            return false;
        }
    }

    public boolean isDisplayed(By by) {
        try {
            waitForElementToBevisible(by);
            boolean isDisplayed = driver.findElement(by).isDisplayed();
                logger.info("Element is displayed:" +getElementDescription(by));
                return driver.findElement(by).isDisplayed();
        } catch (Exception e) {
            logger.error("element is not displayed " + e.getMessage());
            return false;
        }
    }

    public void scrollToElement(By by) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(by);
            js.executeScript("arguments[0].scrollIntoView(true);", element);
        } catch (Exception e) {
            logger.error("unable to scroll to element" + e.getMessage());
        }
    }

    public void waitForPageLoad(int timeOutInSec) {
        try {
            wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> ((JavascriptExecutor) WebDriver)
                    .executeScript("return document.readyState").equals("complete"));
            System.out.println("Page load complete");
        } catch (Exception e) {
            logger.error("Page didnt load within" + timeOutInSec + "seconds" + e.getMessage());
        }
    }

    //method to get desc of ele using By locator
    public String getElementDescription(By locator) {
        //check for null locator or driver to avoid Nullpointer exception
        if (driver == null)
            return "driver is null";
        if (locator == null)
            return "driver is null";
        try {
            WebElement element=driver.findElement(locator);
            String name=element.getDomAttribute("name");
            String id=element.getDomAttribute("id");
            String text=element.getText();
            String className=element.getDomAttribute("class");
            String placeHolder=element.getDomAttribute("placeholder");

            if(isNotEmpty(name)){
                return "Element with name:" + name;
            }else if(isNotEmpty(id)){
                return "Element with id:" + id;
            }else if(isNotEmpty(className)){
                return "Element with classname:" + className;
            }
            else if(isNotEmpty(text)){
                return "Element with text:"+truncate(text,50);
            }else if(isNotEmpty(placeHolder)){
                return "Element with placeholder:"+placeHolder;
            }
        } catch (Exception e) {
            logger.error("unable to describe element:"+e.getMessage());
        }
        return "Unable to describe element";
    }

    //utility method to check Strin is null or empty
    private boolean isNotEmpty(String value){
        return value!=null && !value.isEmpty();
    }

    //utility method to truncate long string
    private String truncate(String value,int maxlength){
        if(value==null || value.length()<=maxlength){
            return value;
        }
        return value.substring(0,maxlength)+"...";
    }

}








