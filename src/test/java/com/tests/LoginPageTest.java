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
import utils.RetryAnalyzer;

import javax.naming.ldap.ExtendedRequest;


public class LoginPageTest extends BaseTest {

    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod
    public void setupPages(){
        loginPage=new LoginPage(DriverFactory.getDriver());
        homePage=new HomePage(DriverFactory.getDriver());
    }

    @Test(dataProvider = "validLoginData",dataProviderClass = DataProviders.class)
    public void verifyvalidLoginTest(String username,String password){
       // ExtentManager.startTest("Valid login test");--This has been implemented in Listener
        ExtentManager.logStep("Navigating to login page and entering creds");
        loginPage.login(username,password);
        ExtentManager.logStep("verifying whether admin tab is visible or not ");
        Assert.assertTrue(homePage.isAdminTabDisplayed());
        homePage.Logout();
        staticwait(2);
    }

    @Test(dataProvider = "invalidLoginData",dataProviderClass = DataProviders.class)
    public void invalidLoginTest(String username,String password){
       // ExtentManager.startTest("Invalid login test");--This has been implemented in Listener
        ExtentManager.logStep("Navigating to login page and entering creds");
        loginPage.login(username,password);
        String expectedMessage="Invalid credentials";
        Assert.assertTrue(loginPage.verifyErrorMessage(expectedMessage));
    }

    //@Test(retryAnalyzer = RetryAnalyzer.class)
    @Test
    public void invalidLoginTestFail(){
        //ExtentManager.startTest("Invalid login test");--This has been implemented in Listener
        ExtentManager.logStep("Navigating to login page and entering creds");
        loginPage.login("admin","admin");
        String expectedMessage="Invalid credentials1";
        Assert.assertTrue(loginPage.verifyErrorMessage(expectedMessage));
    }


}
