package com.qabrains.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.HeaderPage;

public class HeaderTests extends BaseClass {
	

	 private HeaderPage headerPage;

	    //=================================================
	    // Initialization
	    //=================================================

	    @BeforeMethod
	    public void initialize() {

	        loginToApplication();

	        headerPage = new HeaderPage(driver);
	    }

	    //=================================================
	    // Verify Header Elements
	    //=================================================

	    @Test(priority = 1)
	    public void verifyHeaderElementsDisplayed() {

	        // Verify Logo
	        Assert.assertTrue(
	                headerPage.isLogoDisplayed(),
	                "Logo is not displayed");

	        // Verify Cart
	        Assert.assertTrue(
	                headerPage.isCartDisplayed(),
	                "Cart icon is not displayed");

	        // Verify Profile
	        Assert.assertTrue(
	                headerPage.isProfileDisplayed(),
	                "Profile icon is not displayed");
	    }

	    //=================================================
	    // Verify Header Links
	    //=================================================

	    @Test(priority = 2)
	    public void verifyHeaderLinks() {

	        // Verify Logo is clickable
	        headerPage.clickLogo();

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("/ecommerce"),
	                "Logo is not working properly");

	        // Verify Cart is clickable
	        headerPage.clickCart();

	        Assert.assertTrue(
	                headerPage.isCartDisplayed(),
	                "Cart icon is not clickable");

	        // Verify Profile is clickable and dropdown opens
	        headerPage.clickProfile();

	        Assert.assertTrue(
	                headerPage.isProfileDropdownExpanded(),
	                "Profile dropdown is not displayed");
	    }
	}