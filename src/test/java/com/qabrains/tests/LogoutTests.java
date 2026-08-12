package com.qabrains.tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.HeaderPage;
import com.qabrains.page.LoginPage;
import com.qabrains.page.LogoutPage;
import com.qabrains.utils.BrowserUtils;

public class LogoutTests extends BaseClass {
	
	LoginPage loginPage;
	LogoutPage logoutPage;
	BrowserUtils browserUtils;
	HeaderPage headerPage;
	
	@BeforeMethod
    public void initialize() {

        logoutPage = new LogoutPage(driver);
        loginPage = new LoginPage(driver);
        browserUtils = new BrowserUtils(driver);
        headerPage = new HeaderPage(driver);
    }

    @Test(priority = 1)
    public void verifyLogoutOptionDisplayed() {

    	loginToApplication();

        logoutPage.clickProfileButton();

        Assert.assertTrue(
                logoutPage.isLogoutDisplayed(),
                "Logout option is not displayed."
        );
    }

    @Test(priority = 2)
    public void verifyLogoutOptionEnabledAndClickable() {

        loginToApplication();

        logoutPage.clickProfileButton();

        Assert.assertTrue(
                logoutPage.isLogoutEnabled(),
                "Logout option is not enabled."
        );

        logoutPage.clickLogout();

        Assert.assertTrue(
                logoutPage.isConfirmLogoutDisplayed(),
                "Logout confirmation is not displayed."
        );
    }
    
	@Test(priority = 3)
	public void verifySuccessfulLogoutRedirectsToLogin() {

	    loginToApplication();

	    logoutPage.logout();

	    Assert.assertTrue(
	             loginPage.isLoginPageDisplayed(),
	            "User is not redirected to the expected page after logout."
	    );
	}


    @Test(priority = 4)
    public void verifySessionTerminatedAfterLogout() {

    	loginToApplication();

        logoutPage.logout();

        driver.get(
                "https://practice.qabrains.com/ecommerce"
        );

        Assert.assertTrue(
                 loginPage.isLoginPageDisplayed(),
                "User is not redirected to the expected page after logout."
        );
    }


	@Test(priority = 5)
	public void verifyBrowserBackAfterLogout() {

	    loginToApplication();

	    logoutPage.logout();

	    String afterLogoutUrl =
	            driver.getCurrentUrl();

	    browserUtils.back();

	    String afterBackUrl =
	            driver.getCurrentUrl();

	    Assert.assertNotEquals(
	            afterBackUrl,
	            afterLogoutUrl,
	            "Browser Back did not navigate to the previous page."
	    );
	}


    @Test(priority = 6)
    public void verifyBrowserForwardAfterLogout(){

    	loginToApplication();

        logoutPage.logout();

        String afterLogoutUrl =
                driver.getCurrentUrl();

        browserUtils.back();

        browserUtils.forward();

        String afterForwardUrl =
                driver.getCurrentUrl();

        Assert.assertEquals(
                afterForwardUrl,
                afterLogoutUrl,
                "Browser Forward did not return to the logout page."
        );
    }

    @Test(priority = 7)
    public void verifyPageRefreshAfterLogout() {
    	 loginToApplication();

    	    logoutPage.logout();

    	    String afterLogoutUrl =
    	            driver.getCurrentUrl();

    	    browserUtils.refreshPage();

    	    String afterRefreshUrl =
    	            driver.getCurrentUrl();

    	    Assert.assertEquals(
    	            afterRefreshUrl,
    	            afterLogoutUrl,
    	            "Application did not remain on the expected page after refresh."
    	    );
    }


	    @Test(priority = 8)
	    public void verifyDirectHomepageAccessAfterLogout(){
	
	        loginToApplication();
	
	        logoutPage.logout();
	
	        driver.get(
	                "https://practice.qabrains.com/ecommerce"
	        );
	
	        Assert.assertTrue(
	                loginPage.isLoginPageDisplayed(),
	                "Homepage is accessible after logout."
	        );
	    }



    @Test(priority = 9)
    public void verifyDirectCartAccessAfterLogout(){

    	 loginToApplication();

    	    logoutPage.logout();

    	    driver.get(
    	            "https://practice.qabrains.com/ecommerce/cart"
    	    );
    	    
    	    Assert.assertTrue(
    	            loginPage.isLoginPageDisplayed(),
    	            "Cart page is accessible after logout."
    	    );
    }


    @Test(priority = 10)
    public void verifyDirectProductDetailsAccessAfterLogout(){

        loginToApplication();

        logoutPage.logout();

        driver.get(
                "https://practice.qabrains.com/ecommerce/product-details?id=1"
        );

        Assert.assertTrue(
        		loginPage.isLoginPageDisplayed(),
                "Product Details page is accessible after logout."
        );
    }


    @Test(priority = 11)
    public void verifyDirectCheckoutAccessAfterLogout(){

        loginToApplication();

        logoutPage.logout();

        driver.get(
                "https://practice.qabrains.com/ecommerce/checkout-info"
        );

        Assert.assertTrue(
        		loginPage.isLoginPageDisplayed(),
                "Checkout page is accessible after logout."
        );
    }


    @Test(priority = 12)
    public void verifyLogoutOptionHiddenOnLoginPage(){

        loginToApplication();

        logoutPage.logout();

        Assert.assertTrue(
        		loginPage.isLoginPageDisplayed(),
                "Login page is not displayed."
        );
    }


    @Test(priority = 13)
    public void verifyLoginAgainAfterLogout() {

        loginToApplication();

        logoutPage.logout();

        loginPage.login(
                "test@qabrains.com",
                "Password123"
        );

        loginPage.waitForSuccessfulLogin();

        Assert.assertTrue(
        		logoutPage.isProfileButtonDisplayed(),
                "User could not log in again after logout."
        );
    }


    @Test(priority = 14)
    public void verifyLogoutUsingKeyboardNavigation(){

        loginToApplication();
        
        logoutPage.logoutUsingKeyboard();

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Logout using keyboard navigation failed."
        );
    }


    @Test(priority = 15)
    public void verifyLogoutAfterPageRefresh(){

        loginToApplication();
        loginPage.waitForSuccessfulLogin();

        driver.navigate().refresh();

        logoutPage.clickProfileButton();

        Assert.assertTrue(
                logoutPage.isLogoutDisplayed(),
                "Logout option is not displayed after page refresh."
        );

        logoutPage.clickLogout();
        logoutPage.clickConfirmLogout();

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Logout failed after page refresh."
        );
    }


    @Test(priority = 16)
    public void verifyLogoutInMultipleTabs(){

    	loginToApplication();

        // Store first tab
        String firstTab = driver.getWindowHandle();

        // Open second tab
        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("https://practice.qabrains.com/ecommerce");

        // Store second tab
        String secondTab = driver.getWindowHandle();

        // Go back to first tab
        driver.switchTo().window(firstTab);

        // Logout from first tab
        logoutPage.logout();

        // Go to second tab
        driver.switchTo().window(secondTab);

        // Refresh second tab
        driver.navigate().refresh();

        // Verify session is terminated
        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Second tab still has an active session."
        );
    }

	@Test(priority = 17)
	public void verifyLogoutAtDifferentZoomLevels() {

	    int[] zoomLevels = {80, 100, 125, 150};

	    JavascriptExecutor js =
	            (JavascriptExecutor) driver;

	    for (int zoom : zoomLevels) {

	        loginToApplication();

	        js.executeScript(
	                "document.body.style.zoom='" + zoom + "%'"
	        );

	        logoutPage.clickProfileButton();

	        Assert.assertTrue(
	                logoutPage.isLogoutDisplayed(),
	                "Logout option is not displayed at "
	                        + zoom + "% zoom."
	        );

	        logoutPage.clickLogout();

	        logoutPage.clickConfirmLogout();

	        Assert.assertTrue(
	                loginPage.isLoginPageDisplayed(),
	                "Logout failed at "
	                        + zoom + "% zoom."
	        );

	        js.executeScript(
	                "document.body.style.zoom='100%'"
	        );
	    }
	}

    @Test(priority = 18)
    public void verifyRepeatedLoginAndLogout() {
        for (int i = 0; i < 5; i++) {

            loginToApplication();

            logoutPage.logout();

            Assert.assertTrue(
            		loginPage.isLoginPageDisplayed(),
                    "Logout failed during iteration "
                            + (i + 1)
            );
        }
    }

}
