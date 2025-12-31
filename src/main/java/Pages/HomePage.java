package Pages;

import actiondriver.ActionDriver;
import driverManager.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    //private WebDriver driver;
    private ActionDriver actionDriver;

    private By adminTab=By.xpath("//span[text()='Admin']");
    private By userIdbtn=By.className("oxd-userdropdown-name");
    private By logoutbtn=By.xpath("//a[text()='Logout']");
    private By orangeHRMlogo=By.xpath("//div[@class='oxd-brand-banner']//img");

   /* public HomePage(WebDriver driver){
        this.actionDriver=new ActionDriver(driver);
    }*/

    public HomePage(WebDriver driver){
        this.actionDriver= DriverFactory.getActionDriver();
    }

    public boolean isAdminTabDisplayed(){
        return actionDriver.isDisplayed(adminTab);
    }

    public boolean isOrangeHRMLogoDisplayed(){
        return actionDriver.isDisplayed(orangeHRMlogo);
    }

    public void Logout(){
        actionDriver.click(userIdbtn);
        actionDriver.click(logoutbtn);
    }




}
