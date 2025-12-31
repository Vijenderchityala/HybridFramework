package Pages;

import actiondriver.ActionDriver;
import base.BaseTest;
import driverManager.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    //private WebDriver driver;
    private ActionDriver actionDriver;

    private By userNameField=By.name("username");
    private By passwordField=By.name("password");
    private By loginbtn=By.xpath("//button[normalize-space()='Login']");
    private By errorMessage=By.xpath("//p[text()='Invalid credentials']");

   /* public LoginPage(WebDriver driver){
        this.actionDriver=new ActionDriver(driver);
    }*/

    public LoginPage(WebDriver driver){
        this.actionDriver= DriverFactory.getActionDriver();
    }

    public void login(String username,String password){
       actionDriver.enterText(userNameField,username);
       actionDriver.enterText(passwordField,password);
       actionDriver.click(loginbtn);
    }

    public boolean isErrordisplayed(){
       return actionDriver.isDisplayed(errorMessage);
    }

    public String getErrorText(){
       return actionDriver.getText(errorMessage);
    }

    public boolean verifyErrorMessage(String expectedText){
       return  actionDriver.compareText(errorMessage,expectedText);
    }




}
