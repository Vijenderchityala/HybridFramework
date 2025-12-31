package com.tests;

import Pages.HomePage;
import Pages.LoginPage;
import base.BaseTest;
import driverManager.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.DataProviders;
import utils.ExtentManager;

public class HomePageTest extends BaseTest {

    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod
    public void setupPages(){
        loginPage=new LoginPage(DriverFactory.getDriver());
        homePage=new HomePage(DriverFactory.getDriver());
    }

    @Test(dataProvider = "validLoginData",dataProviderClass = DataProviders.class)
    public void verifyOrangeHRMLogo(String username,String password){
       // ExtentManager.startTest("HomePage test");--This has been implemented in Listener
        ExtentManager.logStep("Navigating to login page and entering creds");
    loginPage.login(username,password);
        ExtentManager.logStep("Check whether logo is displayed");
    Assert.assertTrue(homePage.isOrangeHRMLogoDisplayed());
    }

}
