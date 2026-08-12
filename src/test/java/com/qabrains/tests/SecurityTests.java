package com.qabrains.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.LoginPage;
import com.qabrains.utils.ConfigReader;
import com.qabrains.utils.ExcelUtils;
import com.qabrains.utils.WaitUtils;

public class SecurityTests extends BaseClass {
	
	@Test(priority = 1)
    public void verifyUserSessionAfterLogin() throws Exception {

		ConfigReader config = new ConfigReader();

        LoginPage login = new LoginPage(driver);

        login.login(
                config.getProperty("username"),
                config.getProperty("password"));
        
        WaitUtils waitUtils = new WaitUtils(driver);

     // Wait until login page is gone
        waitUtils.waitForURLNotContains("login");
        
        Assert.assertFalse(
                driver.getCurrentUrl().contains("/login"),
                "Login was not successful"
        );

        driver.navigate().refresh();
        
     // Wait again after refresh
        waitUtils.waitForURLNotContains("login");

        Assert.assertFalse(
                driver.getCurrentUrl().contains("/login"),
                "User session expired after page refresh"
        );
    }

    @Test(priority = 2)
    public void verifyAuthenticationBasedNavigation() throws Exception {

        ExcelUtils excel = new ExcelUtils("src/test/resources/TestData.xlsx");

        LoginPage login = new LoginPage(driver);

        login.login(
                excel.getData(1, 0),
                excel.getData(1, 1));

        WaitUtils waitUtils = new WaitUtils(driver);

        waitUtils.waitForURLContains("ecommerce");

        String protectedUrl =
                "https://practice.qabrains.com/ecommerce/cart";

        // Logout
        login.logout();

        waitUtils.waitForURLContains("login");

        // Access protected URL after logout
        driver.get(protectedUrl);

        waitUtils.waitForURLContains("login");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("login"),
                "Protected page is accessible after logout"
        );
    }

}
