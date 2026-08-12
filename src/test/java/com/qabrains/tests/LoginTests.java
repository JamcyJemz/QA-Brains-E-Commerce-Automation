package com.qabrains.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.LoginPage;
import com.qabrains.utils.ConfigReader;
import com.qabrains.utils.WaitUtils;

public class LoginTests extends BaseClass {

	private LoginPage loginPage;
	private ConfigReader config;
	private WaitUtils waitUtils;
	
	
	//=================================================
    // Initialization
    //=================================================
	
	@BeforeMethod
    private void initialize() throws Exception {

        loginPage = new LoginPage(driver);
        config = new ConfigReader();
        waitUtils = new WaitUtils(driver);

    }
	
	//=================================================
    // Login Test Cases
    //=================================================

	@Test(priority = 1)
    public void verifyLoginPageLoaded() {

        Assert.assertTrue(
                driver.getCurrentUrl().contains("login"),
                "Login page is not displayed"
        );
    }

    @Test(priority = 2)
    public void verifyEmailFieldDisplayed() {

        Assert.assertTrue(
                loginPage.isEmailDisplayed(),
                "Email textbox is not displayed"
        );

        Assert.assertTrue(
                loginPage.isEmailEnabled(),
                "Email textbox is disabled"
        );
    }

    @Test(priority = 3)
    public void verifyPasswordFieldDisplayed() {

        Assert.assertTrue(
                loginPage.isPasswordDisplayed(),
                "Password textbox is not displayed"
        );

        Assert.assertTrue(
                loginPage.isPasswordEnabled(),
                "Password textbox is disabled"
        );
    }

    @Test(priority = 4)
    public void verifyLoginButtonDisplayed() {

        Assert.assertTrue(
                loginPage.isLoginButtonDisplayed(),
                "Login button is not displayed"
        );

        Assert.assertTrue(
                loginPage.isLoginButtonEnabled(),
                "Login button is disabled"
        );
    }

    @Test(priority = 5)
    public void verifyPasswordMasked() {

        Assert.assertTrue(
                loginPage.isPasswordMasked(),
                "Password is visible"
        );
    }

    @Test(priority = 6)
    public void verifyCurrentURL() {

        Assert.assertTrue(
                loginPage.getCurrentURL().contains("login"),
                "Incorrect URL"
        );
    }

    @Test(priority = 7)
    public void verifyPageTitle() {

        Assert.assertFalse(
                loginPage.getPageTitle().isEmpty(),
                "Page title is empty"
        );
    }

    @Test(priority = 8)
    public void verifyPasswordReveal() {

        loginPage.enterPassword(
                config.getProperty("password")
        );

        Assert.assertTrue(
                loginPage.isPasswordMasked(),
                "Password is not masked initially"
        );

        loginPage.clickEyeIcon();

        Assert.assertTrue(
                loginPage.isPasswordVisible(),
                "Password is not visible after clicking eye icon"
        );
    }

    @Test(priority = 9)
    public void verifyLoginUsingEnterKey() {

        loginPage.loginUsingEnterKey(
                config.getProperty("username"),
                config.getProperty("password")
        );

        waitUtils.waitForURLNotContains("login");

        Assert.assertTrue(
                loginPage.isLoggedIn(),
                "Login using Enter key failed"
        );
    }

    @Test(priority = 10)
    public void verifyLogout() {

        loginPage.login(
                config.getProperty("username"),
                config.getProperty("password")
        );

        waitUtils.waitForURLContains("ecommerce");

        loginPage.logout();

        waitUtils.waitForURLContains("login");

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Logout failed"
        );
    }

	
}
