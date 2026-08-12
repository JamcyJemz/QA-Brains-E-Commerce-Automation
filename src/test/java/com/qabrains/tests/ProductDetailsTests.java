package com.qabrains.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.HomePage;
import com.qabrains.page.ProductDetailsPage;
import com.qabrains.utils.BrowserUtils;

public class ProductDetailsTests extends BaseClass {

    HomePage homePage;
    ProductDetailsPage productDetailsPage;
    BrowserUtils browserUtils;

    @BeforeMethod
    public void pageSetup() {

        homePage = new HomePage(driver);
        productDetailsPage = new ProductDetailsPage(driver);
        browserUtils = new BrowserUtils(driver);

    }
    
    @Test(priority = 1)
    public void verifyAllProductCardsAreClickable() {

        loginToApplication();

        int totalProducts = homePage.getAllProducts().size();

        for (int i = 0; i < totalProducts; i++) {

            homePage.clickProduct(i);

            productDetailsPage.waitForProductDetailsPage();

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("product-details"),
                    "Product " + (i + 1) + " details page was not opened.");

            Assert.assertTrue(
                    productDetailsPage.isProductNameDisplayed(),
                    "Product name is not displayed for Product " + (i + 1));

            productDetailsPage.clickBackToProducts();

            homePage.waitForProductsPage();

            Assert.assertTrue(
                    homePage.isProductsPageDisplayed(),
                    "Products page was not displayed after returning.");
        }
    }

    @Test(priority = 2)
    public void verifyBackToProductsLinkDisplayed() {
    	
    	 loginToApplication();

        homePage.clickFirstProduct();

        Assert.assertTrue(productDetailsPage.isBackToProductsDisplayed());

    }

    @Test(priority = 3)
    public void verifyBackToProductsNavigation() {
    	
    	loginToApplication();

        homePage.clickFirstProduct();

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickBackToProducts();

        homePage.waitForProductsPage();

        Assert.assertTrue(
                homePage.isProductsPageDisplayed(),
                "Products page was not displayed after clicking 'Back to Products'.");

    }

    @Test(priority = 4)
    public void verifyProductDetailsPageLoaded() {
    	
    	loginToApplication();

        homePage.clickFirstProduct();

        productDetailsPage.waitForProductDetailsPage();

        Assert.assertTrue(
                productDetailsPage.isProductNameDisplayed(),
                "Product name is not displayed.");

        Assert.assertTrue(
                productDetailsPage.isDescriptionDisplayed(),
                "Product description is not displayed.");

        Assert.assertTrue(
                productDetailsPage.isPriceDisplayed(),
                "Product price is not displayed.");

        Assert.assertTrue(
                productDetailsPage.isQuantityLabelDisplayed(),
                "Quantity label is not displayed.");

        Assert.assertTrue(
                productDetailsPage.isQuantityDisplayed(),
                "Quantity field is not displayed.");

        Assert.assertTrue(
                productDetailsPage.isAddToCartDisplayed(),
                "Add to Cart button is not displayed.");

        Assert.assertTrue(
                productDetailsPage.isWishlistDisplayed(),
                "Wishlist button is not displayed.");

    }
    
    @Test(priority = 5)
    public void verifyAllProductDetailsPagesLoaded() {

        loginToApplication();

        int totalProducts = homePage.getAllProducts().size();

        for (int i = 0; i < totalProducts; i++) {
 
            homePage.clickProduct(i);

            productDetailsPage.waitForProductDetailsPage();

            Assert.assertTrue(productDetailsPage.isProductNameDisplayed());
            Assert.assertTrue(productDetailsPage.isDescriptionDisplayed());
            Assert.assertTrue(productDetailsPage.isPriceDisplayed());
            Assert.assertTrue(productDetailsPage.isQuantityLabelDisplayed());
            Assert.assertTrue(productDetailsPage.isQuantityDisplayed());
            Assert.assertTrue(productDetailsPage.isAddToCartDisplayed());
            Assert.assertTrue(productDetailsPage.isWishlistDisplayed());

            productDetailsPage.clickBackToProducts();
            homePage.waitForProductsPage();
        }
    }
  
    @Test(priority = 6)
    public void verifyDefaultQuantityIsOne() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        Assert.assertEquals(productDetailsPage.getQuantity(), "1");

    }
    
    @Test(priority = 7)
    public void verifyPlusButtonIncreasesQuantity() {

        loginToApplication();
        
        int totalProducts = homePage.getAllProducts().size();

        for (int i = 0; i < totalProducts; i++) {

        homePage.clickProduct(i);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickPlusButton();

        Assert.assertEquals(
                productDetailsPage.getQuantity(),
                "2",
                "Quantity did not increase for Product " + (i + 1));
        
        productDetailsPage.clickBackToProducts();

        homePage.waitForProductsPage();
    }

    }
    
    @Test(priority = 8)
    public void verifyMinusButtonDecreasesQuantity() {

        loginToApplication();
    
    	int totalProducts = homePage.getAllProducts().size();
    	
    	for (int i = 0; i < totalProducts; i++) {

        homePage.clickProduct(i);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickPlusButton();

        productDetailsPage.clickMinusButton();

        Assert.assertEquals(productDetailsPage.getQuantity(), 
        		"1", 
        		"Quantity did not decrease for Product " + (i + 1) );
        
        productDetailsPage.clickBackToProducts();
        
        homePage.waitForProductsPage();
    	}

    }
    
    @Test(priority = 9)
    public void verifyQuantityDoesNotGoBelowOneForAllProducts() {

        loginToApplication();

        int totalProducts = homePage.getAllProducts().size();

        for (int i = 0; i < totalProducts; i++) {

            homePage.clickProduct(i);

            productDetailsPage.waitForProductDetailsPage();

            productDetailsPage.clickMinusButton();

            Assert.assertEquals(
                    productDetailsPage.getQuantity(),
                    "1",
                    "Quantity went below 1 for Product " + (i + 1));

            productDetailsPage.clickBackToProducts();

            homePage.waitForProductsPage();
        }
    }
    
    @Test(priority = 10)
    public void verifyMultiplePlusClicks() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickPlusButton(5);

        Assert.assertEquals(productDetailsPage.getQuantity(), "6");

    }
    
    @Test(priority = 11)
    public void verifyMultipleMinusClicks() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickPlusButton(5);

        productDetailsPage.clickMinusButton(5);

        Assert.assertEquals(productDetailsPage.getQuantity(), "1");

    }
    
    @Test(priority = 12)
    public void verifyQuantityFieldIsReadOnly() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        Assert.assertTrue(productDetailsPage.isQuantityReadOnly());

    }
    
    @Test(priority = 13)
    public void verifyAddToCartButtonClickable() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        Assert.assertTrue(
                productDetailsPage.isAddToCartEnabled(),
                "Add to Cart button is not enabled.");

        productDetailsPage.clickAddToCart();

    }
    
    @Test(priority = 14)
    public void verifyProductCanBeAddedToCart() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickAddToCart();

        Assert.assertTrue(
                productDetailsPage.isSuccessToastDisplayed(),
                "Success message is not displayed.");

    }
    
    @Test(priority = 15)
    public void verifySelectedQuantityCanBeAddedToCart() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickPlusButton(2);

        productDetailsPage.clickAddToCart();

    }
    
    @Test(priority = 16)
    public void verifyAddToCartForAllProducts() {

        loginToApplication();

        int totalProducts = homePage.getAllProducts().size();

        for (int i = 0; i < totalProducts; i++) {

            homePage.clickProduct(i);

            productDetailsPage.waitForProductDetailsPage();

            productDetailsPage.clickAddToCart();

            productDetailsPage.clickBackToProducts();

            homePage.waitForProductsPage();

        }

    }
    	
    @Test(priority = 17)
    public void verifyWishlistButtonClickable() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        Assert.assertTrue(
                productDetailsPage.isWishlistEnabled(),
                "Wishlist button is not enabled.");

        productDetailsPage.clickWishlist();
    }
   
    @Test(priority = 18)
    public void verifyProductCanBeAddedToWishlist() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickWishlist();

        Assert.assertEquals(
                productDetailsPage.getAddedToFavoritesMessage(),
                "Added to favorites");

        productDetailsPage.waitForAddedToastToDisappear();
    }
    	
    @Test(priority = 19)
    public void verifyProductCanBeRemovedFromWishlist() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickWishlist();

        productDetailsPage.waitForAddedToastToDisappear();

        productDetailsPage.clickWishlist();

        Assert.assertEquals(
                productDetailsPage.getRemovedFromFavoritesMessage(),
                "Removed from favorites");

        productDetailsPage.waitForRemovedToastToDisappear();
    }
    
    @Test(priority = 20)
    public void verifyWishlistToggle() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickWishlist();

        Assert.assertEquals(
                productDetailsPage.getAddedToFavoritesMessage(),
                "Added to favorites");

        productDetailsPage.waitForAddedToastToDisappear();

        productDetailsPage.clickWishlist();

        Assert.assertEquals(
                productDetailsPage.getRemovedFromFavoritesMessage(),
                "Removed from favorites");
    }
    
    @Test(priority = 21)
    public void verifyAllProductsCanBeAddedAndRemovedFromWishlist() {

        loginToApplication();

        int totalProducts = homePage.getAllProducts().size();

        for (int i = 0; i < totalProducts; i++) {

            homePage.clickProduct(i);

            productDetailsPage.waitForProductDetailsPage();

            // Add to Wishlist
            productDetailsPage.clickWishlist();

            Assert.assertEquals(
                    productDetailsPage.getAddedToFavoritesMessage(),
                    "Added to favorites",
                    "Product " + (i + 1) + " was not added to Wishlist.");

            productDetailsPage.waitForAddedToastToDisappear();

            // Remove from Wishlist
            productDetailsPage.clickWishlist();

            Assert.assertEquals(
                    productDetailsPage.getRemovedFromFavoritesMessage(),
                    "Removed from favorites",
                    "Product " + (i + 1) + " was not removed from Wishlist.");

            productDetailsPage.waitForRemovedToastToDisappear();

            productDetailsPage.clickBackToProducts();

            homePage.waitForProductsPage();

        }
	  }
    
    @Test(priority = 22)
    public void verifyBrowserBackNavigation() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        browserUtils.back();

        homePage.waitForProductsPage();

        Assert.assertTrue(
                homePage.isProductsPageDisplayed(),
                "Products page was not displayed after browser back.");
    }
    
    @Test(priority = 23)
    public void verifyProductDetailsPageAfterRefresh() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        browserUtils.refreshPage();

        productDetailsPage.waitForProductDetailsPage();

        Assert.assertTrue(
                productDetailsPage.isProductNameDisplayed(),
                "Product Details page did not load correctly after refresh.");

        Assert.assertTrue(
                productDetailsPage.isAddToCartDisplayed(),
                "Add to Cart button is not displayed after refresh.");
    }
    
    @Test(priority = 24)
    public void verifyQuantityResetsAfterReopeningProduct() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickPlusButton();

        Assert.assertEquals(productDetailsPage.getQuantity(), "2");

        productDetailsPage.clickBackToProducts();

        homePage.waitForProductsPage();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        Assert.assertEquals(
                productDetailsPage.getQuantity(),
                "1",
                "Quantity did not reset after reopening the product.");
    }
    
    @Test(priority = 25)
    public void verifyRepeatedAddToCartClicks() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        for (int i = 0; i < 5; i++) {
            productDetailsPage.clickAddToCart();
            productDetailsPage.waitForSuccessToastToDisappear();
        }

        Assert.assertTrue(
                productDetailsPage.isAddToCartDisplayed(),
                "Add to Cart button is not displayed after repeated clicks.");
    }
    
    
    
    

}
