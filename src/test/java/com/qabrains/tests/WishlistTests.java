package com.qabrains.tests;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.HomePage;
import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class WishlistTests extends BaseClass {
	
	HomePage homePage;
	 WaitUtils wait;
	 BrowserUtils browserUtils;
	 
	 @BeforeMethod
	    public void initialize() {

	        homePage = new HomePage(driver);
	        browserUtils = new BrowserUtils(driver);
	    }
	
	 @Test(priority = 1)
	 public void verifyWishlistIconDisplayed() {

		 loginToApplication();

		    homePage = new HomePage(driver);

		    Assert.assertEquals(homePage.getWishlistIcons().size(),
		            9,
		            "Wishlist icons are not displayed for all products.");
	 }
	 
	 @Test(priority = 2)
	 public void verifyWishlistIconClickable() {

	     loginToApplication();

	     homePage = new HomePage(driver);

	     List<WebElement> wishlistIcons = homePage.getWishlistIcons();

	     for (int i = 0; i < wishlistIcons.size(); i++) {

	         Assert.assertTrue(wishlistIcons.get(i).isDisplayed(),
	                 "Wishlist icon " + (i + 1) + " is not displayed.");

	         Assert.assertTrue(wishlistIcons.get(i).isEnabled(),
	                 "Wishlist icon " + (i + 1) + " is not clickable.");

	 }
}
	 
	 @Test(priority = 3)
	 public void verifyAllProductsCanBeAddedToWishlist() {

	     loginToApplication();

	     homePage = new HomePage(driver);

	     int count = homePage.getWishlistIcons().size();

	     JavascriptExecutor js = (JavascriptExecutor) driver;

	     for (int i = 0; i < count; i++) {

	         WebElement icon = homePage.getWishlistIcons().get(i);

	         js.executeScript("arguments[0].scrollIntoView({block:'center'});", icon);   

	         js.executeScript("arguments[0].click();", icon);
	     }
	 }
	 
	 
	 @Test(priority = 4)
	 public void verifyWishlistAddSuccessMessage() {

	     loginToApplication();

	     homePage = new HomePage(driver);

	     homePage.clickWishlistIcon();

	     Assert.assertEquals(homePage.getSuccessMessage(),
	             "Added to favorites",
	             "Incorrect success message.");
	 }
	 
	 @Test(priority = 5)
	 public void verifyWishlistRemoveSuccessMessage() throws InterruptedException {

		 loginToApplication();

		    homePage = new HomePage(driver);

		    // Ensure at least one product is in the wishlist
		    if (homePage.getWishlistCount() == 0) {

		        homePage.clickWishlistIcon();

		        homePage.waitForSuccessToastToDisappear();
		    }

		    homePage.waitForProfileMenuToBeClickable();

		    homePage.openProfileMenu();

		    homePage.openWishlist();

		    homePage.removeProductFromWishlist();

		    homePage.waitForSuccessToastToDisappear();

		    Assert.assertEquals(
		            homePage.getRemoveMessage(),
		            "Removed from favorites",
		            "Incorrect removal message.");
	 }
	 
	 @Test(priority = 6)
	 public void verifyProductRemovedFromWishlist() throws InterruptedException {

	     loginToApplication();

	     homePage = new HomePage(driver);

	     int count = homePage.getWishlistIcons().size();

	     // Add all products
	     for (int i = 0; i < count; i++) {

	         homePage.clickWishlistIcon(i);
	         homePage.waitForSuccessToastToDisappear();
	     }

	     JavascriptExecutor js = (JavascriptExecutor) driver;
	     js.executeScript("window.scrollTo(0,0);");

	     homePage.waitForSuccessToastToDisappear();
	     
	     Thread.sleep(6000);
	     homePage.waitForProfileMenuToBeClickable();

	     homePage.openProfileMenu();
	     homePage.openWishlist();

	     homePage.waitForWishlistPageToLoad();

	     while (!homePage.isWishlistEmpty()) {

	         homePage.removeFirstWishlistProduct();

	         homePage.waitForSuccessToastToDisappear();

	         //homePage.waitForWishlistPageToLoad();
	     }

	     Assert.assertTrue(
	             homePage.isWishlistEmpty(),
	             "Wishlist is not empty after removing all products.");
	 }

}
