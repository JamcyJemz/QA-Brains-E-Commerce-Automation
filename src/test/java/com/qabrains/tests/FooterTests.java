package com.qabrains.tests;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.FooterPage;
import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class FooterTests extends BaseClass {
	
	FooterPage footerPage;
    BrowserUtils browserUtils;
    WaitUtils waitUtils;
    
    @BeforeMethod
    public void initializePages() {

        footerPage = new FooterPage(driver);
        browserUtils = new BrowserUtils(driver);
        waitUtils = new WaitUtils(driver);
    }

	
	@Test
    public void verifyFooterVisibility() {
		
		loginToApplication();
		browserUtils.scrollToElement(footerPage.getFooter());

        Assert.assertTrue(
                footerPage.isFooterDisplayed(),
                "Footer is not displayed");
    }
	
	@Test
	public void verifyCompanyLogoLink() {

	    loginToApplication();

	    WebElement logoLink = footerPage.getCompanyLogoLink();

	    // Verify logo link visibility
	    Assert.assertTrue(
	            logoLink.isDisplayed(),
	            "Company logo link is not displayed"
	    );


	    // Verify clickable
	    Assert.assertTrue(
	            logoLink.isEnabled(),
	            "Company logo link is not clickable"
	    );
	    

	  //Retrieve and validate the URL from the href attribute
	    String href = logoLink.getAttribute("href");

	    Assert.assertNotNull(
	            href,
	            "Company logo URL is missing"
	    );


	    // Click and verify navigation
	    String parentWindow = driver.getWindowHandle();


	    browserUtils.clickElement(logoLink);

	    // Switch if new tab opens
	    browserUtils.switchToNewTab(parentWindow);


	    // Verify navigation
	    Assert.assertTrue(
	            driver.getCurrentUrl().contains("qabrains.com"),
	            "Company logo navigation failed"
	    );


	    // Close new tab if opened
	    if(!driver.getWindowHandle().equals(parentWindow)) {

	        driver.close();

	        driver.switchTo().window(parentWindow);
	    }
	}

    @Test
    public void verifyQATopicLinks() {
    	loginToApplication();

        browserUtils.scrollToElement(footerPage.getFooter());

        List<WebElement> links = footerPage.getQATopicLinks();

        for (int i = 0; i < links.size(); i++) {

            // Refresh elements after returning from each tab
            links = footerPage.getQATopicLinks();

            WebElement link = links.get(i);

            String linkText = link.getText();
            String href = link.getAttribute("href");

            Assert.assertTrue(
                    link.isDisplayed(),
                    linkText + " is not displayed"
            );

            Assert.assertTrue(
                    link.isEnabled(),
                    linkText + " is not enabled"
            );

            Assert.assertNotNull(
                    href,
                    linkText + " href is missing"
            );

            // Store parent window
            String parentWindow = driver.getWindowHandle();

            // Click link
            browserUtils.clickElement(link);

            // Switch to new tab
            browserUtils.switchToNewTab(parentWindow);

            // Wait for page to load
            waitUtils.waitForURLContains("qabrains");

            // Verify navigation
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("qabrains"),
                    linkText + " navigation failed"
            );

            // Close new tab
            driver.close();

            // Switch back to original tab
            driver.switchTo().window(parentWindow);

            // Scroll back to footer
            browserUtils.scrollToElement(
                    footerPage.getFooter()
            );
        }
  }

    @Test
    public void verifyQuickLinks() {
    	loginToApplication();
 
        browserUtils.scrollToElement(footerPage.getFooter());

        List<WebElement> links = footerPage.getQuickLinks();

        for (int i = 0; i < links.size(); i++) {

            links = footerPage.getQuickLinks();

            WebElement link = links.get(i);

            String linkText = link.getText();
            String href = link.getAttribute("href");

            Assert.assertTrue(
                    link.isDisplayed(),
                    linkText + " is not displayed"
            );

            Assert.assertTrue(
                    link.isEnabled(),
                    linkText + " is not enabled"
            );

            Assert.assertNotNull(
                    href,
                    linkText + " href is missing"
            );

            // Store current window
            String parentWindow = driver.getWindowHandle();

            // Click link
            browserUtils.clickElement(link);

            // Switch to new tab
            browserUtils.switchToNewTab(parentWindow);

            // Wait for page load
            waitUtils.waitForURLContains("qabrains");

            // Verify navigation
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("qabrains.com"),
                    linkText + " navigation failed"
            );

            // Close new tab
            driver.close();

            // Switch back to original tab
            driver.switchTo().window(parentWindow);

            // Scroll back to footer
            browserUtils.scrollToElement(
                    footerPage.getFooter()
            );
       
        }
    }
	
	@Test
	public void verifySocialMediaLinks() {

		loginToApplication();

	    browserUtils.scrollToElement(footerPage.getFooter());

	    List<WebElement> links = footerPage.getSocialMediaLinks();
	    
	    //Verify that links are available
	    Assert.assertTrue(
	            links.size() > 0,
	            "No social media links found"
	    );

	    for (int i = 0; i < links.size(); i++) {

	        links = footerPage.getSocialMediaLinks();

	        WebElement link = links.get(i);

	        String href = link.getAttribute("href");

	        Assert.assertTrue(link.isDisplayed());
	        Assert.assertTrue(link.isEnabled());
	        Assert.assertNotNull(href);

	        String parentWindow = driver.getWindowHandle();

	        browserUtils.clickElement(link);

	        browserUtils.switchToNewTab(parentWindow);

	        waitUtils.waitForURLContains("http");

	        driver.close();

	        driver.switchTo().window(parentWindow);

	        browserUtils.scrollToElement(
	                footerPage.getFooter()
	        );
	    }
	}
	
	
	@Test
	public void verifySupportEmailLink() {

	    loginToApplication();

	    browserUtils.scrollToElement(footerPage.getFooter());

	    WebElement emailLink = footerPage.getSupportEmailLink();

	 // Verify email link is displayed
	    Assert.assertTrue(
	            emailLink.isDisplayed(),
	            "Support email link is not displayed"
	    );

	    // Verify email link is enabled
	    Assert.assertTrue(
	            emailLink.isEnabled(),
	            "Support email link is not clickable"
	    );

	    String href = emailLink.getAttribute("href");

	    // Verify href exists
	    Assert.assertNotNull(
	            href,
	            "Support email href is missing"
	    );

	    // Verify mailto format
	    Assert.assertTrue(
	            href.startsWith("mailto:"),
	            "Support email link is invalid"
	    );

	    // Verify recipient email address
	    String emailAddress = href.replace("mailto:", "");

	    Assert.assertFalse(
	            emailAddress.isEmpty(),
	            "Recipient email address is missing"
	    );
	}

    @Test
    public void verifyCopyright() {
    	
    	loginToApplication();
    	browserUtils.scrollToElement(footerPage.getFooter());

        Assert.assertTrue(
                footerPage.isCopyrightDisplayed(),
                "Copyright text missing");
    }
    
}
