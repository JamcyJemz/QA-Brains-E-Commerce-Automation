package com.qabrains.tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.LoginPage;
import com.qabrains.utils.ConfigReader;
import com.qabrains.utils.WaitUtils;

public class URLTests extends BaseClass {


    @Test

    public void verifyApplicationURL() {

        String expected = "https://practice.qabrains.com/ecommerce/login";

        String actual = driver.getCurrentUrl();

        Assert.assertEquals(actual, expected);

    }
    
    @Test

    public void verifyHTTPS() throws InterruptedException {

        String url = driver.getCurrentUrl();
        
        Assert.assertTrue(url.startsWith("https"));

    }
    
    @Test

    public void verifyURLAfterLogin() throws Exception {

    	ConfigReader config = new ConfigReader();

        LoginPage login = new LoginPage(driver);
        
        login.login(
                config.getProperty("username"),
                config.getProperty("password")
        		);

        WaitUtils waitUtils = new WaitUtils(driver);

        waitUtils.waitForURLContains("ecommerce");

        Assert.assertTrue(driver.getCurrentUrl().contains("ecommerce"));
        
    }
    
    @Test

    public void invalidURL() throws InterruptedException {

        driver.navigate().to("https://practice.qabrains.com/ecommerce/invalidpage");

        Assert.assertTrue(driver.getPageSource().contains("404"));

    }
    
    
    @Test

    public void verifyUpperCaseURL() throws InterruptedException {

    driver.navigate().to("https://practice.qabrains.com/ecommerce/Login");

    Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("login"));

    }
    
    @Test

    public void verifyProtocol() throws InterruptedException {

    driver.navigate().to("https://practice.qabrains.com/ecommerce/login");

    Assert.assertTrue(driver.getCurrentUrl().startsWith("https://"));

    }
    	

}
