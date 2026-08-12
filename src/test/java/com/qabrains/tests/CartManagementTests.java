package com.qabrains.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.CartPage;
import com.qabrains.page.HeaderPage;
import com.qabrains.page.HomePage;
import com.qabrains.page.LoginPage;
import com.qabrains.page.ProductDetailsPage;
import com.qabrains.utils.BrowserUtils;

public class CartManagementTests extends BaseClass {

    LoginPage loginPage;
    HeaderPage headerPage;
    HomePage homePage;
    ProductDetailsPage productDetailsPage;
    CartPage cartPage;
    BrowserUtils browserUtils;

    @BeforeMethod
    public void pageSetup() {

        loginPage = new LoginPage(driver);
        headerPage = new HeaderPage(driver);
        homePage = new HomePage(driver);
        productDetailsPage = new ProductDetailsPage(driver);
        cartPage = new CartPage(driver);
        browserUtils = new BrowserUtils(driver);

    }
 
    
    //==================== Common Method ====================//

    public void navigateToCart() {

        loginToApplication();
        headerPage.clickCart();
        cartPage.waitForCartPage();
    }
    
    public void navigateToCartWithProduct() {

        loginToApplication();

        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickAddToCart();
        
        productDetailsPage.waitForSuccessToastToDisappear();

        headerPage.clickCart();

        cartPage.waitForCartPage();

    }
    
    public int  navigateToCartWithAllProducts() {

        loginToApplication();

        int totalProducts = homePage.getAllProducts().size();

        for (int i = 0; i < totalProducts; i++) {

            homePage.clickProduct(i);

            productDetailsPage.waitForProductDetailsPage();

            productDetailsPage.clickAddToCart();

            productDetailsPage.waitForSuccessToastToDisappear();

            productDetailsPage.clickBackToProducts();

            homePage.waitForProductsPage();
        }
        
        browserUtils.scrollToTop();

        headerPage.clickCart();

        cartPage.waitForCartPage();
        
        return totalProducts;
    }
    
    //==================== Cart UI ====================//

    @Test(priority = 1)
    public void verifyCartPageDisplayed() {

        navigateToCart();
        
        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page is not displayed.");

    }
    
    @Test(priority = 2)
    public void verifyCartTitleDisplayed() {

        navigateToCart();

        Assert.assertTrue(
                cartPage.isCartTitleDisplayed(),
                "Cart title is not displayed.");

    }
    
    @Test(priority = 3)
    public void verifyProductsDisplayed() {

    	 int expectedProducts = navigateToCartWithAllProducts();

        Assert.assertEquals(
                cartPage.getProductCount(),
                expectedProducts,
                "Not all products are displayed in the cart.");
    }

    @Test(priority = 4)
    public void verifyProductImageDisplayed() {

        int expectedProducts = navigateToCartWithAllProducts();

        Assert.assertEquals(
                cartPage.getProductImageCount(),
                expectedProducts,
                "Not all product images are displayed.");

    }

    @Test(priority = 5)
    public void verifyProductNameDisplayed() {

        int expectedProducts = navigateToCartWithAllProducts();

        Assert.assertEquals(
                cartPage.getProductNameCount(),
                expectedProducts,
                "Not all product names are displayed.");

    }

    @Test(priority = 6)
    public void verifyQuantityLabelDisplayed() {

        int expectedProducts = navigateToCartWithAllProducts();

        Assert.assertEquals(
                cartPage.getQuantityLabelCount(),
                expectedProducts,
                "Not all quantity labels are displayed.");

    }
    
    @Test(priority = 7)
    public void verifyPriceLabelDisplayed() {

        int expectedProducts = navigateToCartWithAllProducts();

        Assert.assertEquals(
                cartPage.getPriceLabelCount(),
                expectedProducts,
                "Not all price labels are displayed.");

    }

    @Test(priority = 8)
    public void verifyTotalLabelDisplayed() {

        int expectedProducts = navigateToCartWithAllProducts();

        Assert.assertEquals(
                cartPage.getTotalLabelCount(),
                expectedProducts,
                "Not all total labels are displayed.");

    }
    
    @Test(priority = 9)
    public void verifyRemoveButtonDisplayed() {

        int expectedProducts = navigateToCartWithAllProducts();

        Assert.assertEquals(
                cartPage.getRemoveButtonCount(),
                expectedProducts,
                "Not all remove buttons are displayed.");

    }

    @Test(priority = 10)
    public void verifyContinueShoppingDisplayed() {

    	 navigateToCartWithProduct();

        Assert.assertTrue(
                cartPage.isContinueShoppingDisplayed(),
                "Continue Shopping button is not displayed.");
    }

    @Test(priority = 11)
    public void verifyDefaultQuantity() {

    	navigateToCartWithProduct();

        Assert.assertEquals(
                cartPage.getQuantity(),
                "1",
                "Default quantity is incorrect.");

    }
    
    @Test(priority = 12)
    public void verifyPlusButtonIncreasesQuantity() {

    	navigateToCartWithProduct();

        cartPage.clickPlusButton();

        Assert.assertEquals(
                cartPage.getQuantity(),
                "2",
                "Quantity did not increase.");

    }
    
    @Test(priority = 13)
    public void verifyMinusButtonDecreasesQuantity() {

    	navigateToCartWithProduct();

        cartPage.clickPlusButton();

        cartPage.clickMinusButton();

        Assert.assertEquals(
                cartPage.getQuantity(),
                "1",
                "Quantity did not decrease.");

    }
    
    @Test(priority = 14)
    public void verifyQuantityDoesNotGoBelowOne() {

    	navigateToCartWithProduct();

        cartPage.clickMinusButton();

        Assert.assertEquals(
                cartPage.getQuantity(),
                "1",
                "Quantity went below one.");

    }
    
    @Test(priority = 15)
    public void verifyMultiplePlusClicks() {

    	navigateToCartWithProduct();

        cartPage.clickPlusButton(5);

        Assert.assertEquals(
                cartPage.getQuantity(),
                "6",
                "Quantity is incorrect after multiple plus clicks.");

    }
    
    @Test(priority = 16)
    public void verifyMultipleMinusClicks() {

    	navigateToCartWithProduct();

        cartPage.clickPlusButton(5);

        cartPage.clickMinusButton(3);

        Assert.assertEquals(
                cartPage.getQuantity(),
                "3",
                "Quantity is incorrect after multiple minus clicks.");

    }
    
    @Test(priority = 17)
    public void verifyPlusButtonDisplayed() {

    	navigateToCartWithProduct();

        Assert.assertTrue(
                cartPage.isPlusButtonDisplayed());

    }
    
    @Test(priority = 18)
    public void verifyMinusButtonDisplayed() {

    	navigateToCartWithProduct();

        Assert.assertTrue(
                cartPage.isMinusButtonDisplayed());

    }
    
    @Test(priority = 19)
    public void verifyUnitPriceDisplayed() {

    	navigateToCartWithProduct();

        Assert.assertFalse(
                cartPage.getUnitPrice().isEmpty(),
                "Unit price is empty.");

    }
    
    @Test(priority = 20)
    public void verifyTotalPriceDisplayed() {

    	navigateToCartWithProduct();

        Assert.assertFalse(
                cartPage.getTotalPrice().isEmpty(),
                "Total price is empty.");

    }
    
    @Test(priority = 21)
    public void verifyTotalUpdatedAfterIncreasingQuantity() {

    	navigateToCartWithProduct();

        double initialTotal = cartPage.getTotalPriceValue();

        cartPage.clickPlusButton();

        double updatedTotal = cartPage.getTotalPriceValue();

        Assert.assertTrue(
                updatedTotal > initialTotal,
                "Total price did not increase.");

    }
    
    @Test(priority = 22)
    public void verifyTotalUpdatedAfterDecreasingQuantity() {

    	navigateToCartWithProduct();

        cartPage.clickPlusButton();

        double increasedTotal = cartPage.getTotalPriceValue();

        cartPage.clickMinusButton();

        double decreasedTotal = cartPage.getTotalPriceValue();

        Assert.assertTrue(
                decreasedTotal < increasedTotal,
                "Total price did not decrease.");

    }
    
    @Test(priority = 23)
    public void verifyTotalCalculation() {

    	navigateToCartWithProduct();

        cartPage.clickPlusButton(2);

        double unitPrice = cartPage.getUnitPriceValue();

        int quantity = Integer.parseInt(cartPage.getQuantity());

        double expectedTotal = unitPrice * quantity;

        double actualTotal = cartPage.getTotalPriceValue();

        Assert.assertEquals(
                actualTotal,
                expectedTotal,
                0.01,
                "Total calculation is incorrect.");

    }
    
    @Test(priority = 24)
    public void verifyCurrencySymbolDisplayed() {

    	navigateToCartWithProduct();

        Assert.assertTrue(
                cartPage.getUnitPrice().startsWith("$"));

        Assert.assertTrue(
                cartPage.getTotalPrice().startsWith("$"));

    }
   
    @Test(priority = 25)
    public void verifyFirstProductCanBeRemoved() {

        int expectedProducts = navigateToCartWithAllProducts();
        
        cartPage.clickFirstRemoveButton();
        
        cartPage.confirmRemove();
        
        Assert.assertEquals(
                cartPage.getProductCount(),
                expectedProducts - 1,
                "First product was not removed.");

    }
    
    @Test(priority = 26)
    public void verifyMiddleProductCanBeRemoved() {

    	int expectedProducts = navigateToCartWithAllProducts();

        cartPage.clickMiddleRemoveButton();

        cartPage.confirmRemove();

        Assert.assertEquals(
                cartPage.getProductCount(),
                expectedProducts - 1,
                "Middle product was not removed.");

    }
    
    @Test(priority = 27)
    public void verifyLastProductCanBeRemoved() {

    	int expectedProducts = navigateToCartWithAllProducts();

        cartPage.clickLastRemoveButton();

        cartPage.confirmRemove();

        Assert.assertEquals(
                cartPage.getProductCount(),
                expectedProducts - 1,
                "Last product was not removed.");

    }
    
    @Test(priority = 28)
    public void verifyProductCountAfterRemovingProduct() {

    	int expectedProducts = navigateToCartWithAllProducts();

        cartPage.clickFirstRemoveButton();

        cartPage.confirmRemove();

        Assert.assertEquals(
                cartPage.getProductCount(),
                expectedProducts - 1,
                "Product count did not decrease.");
    }
    
    @Test(priority = 29)
    public void verifyRemoveAllProducts() {

    	navigateToCartWithAllProducts();

        cartPage.removeAllProducts();

        Assert.assertEquals(
                cartPage.getProductCount(),
                0,
                "Cart is not empty.");

    }
    
    @Test(priority = 30)
    public void verifyCancelRemove() {

        int expectedProducts = navigateToCartWithAllProducts();

        cartPage.clickFirstRemoveButton();

        cartPage.cancelRemove();

        Assert.assertEquals(
                cartPage.getProductCount(),
                expectedProducts,
                "Product was removed after clicking Cancel.");

 }    
    
    @Test(priority = 31)
    public void verifyContinueShoppingNavigation() {

        navigateToCartWithProduct();

        cartPage.clickContinueShopping();

        homePage.waitForProductsPage();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/ecommerce"),
                "Products page is not displayed.");

    }
    
    @Test(priority = 32)
    public void verifyCartRetainsProductsAfterContinueShopping() {

        navigateToCartWithProduct();

        cartPage.clickContinueShopping();

        homePage.waitForProductsPage();

        headerPage.clickCart();

        cartPage.waitForCartPage();

        Assert.assertEquals(
                cartPage.getProductCount(),
                1,
                "Cart product was lost after Continue Shopping.");

    }
    
    @Test(priority = 33)
    public void verifyEmptyCartMessageDisplayed() {

        navigateToCartWithAllProducts();

        cartPage.removeAllProducts();

        Assert.assertTrue(
                cartPage.isEmptyCartMessageDisplayed(),
                "Empty cart message is not displayed.");

    }
    
    @Test(priority = 34)
    public void verifyNoProductsDisplayedAfterRemovingAllProducts() {

        navigateToCartWithAllProducts();

        cartPage.removeAllProducts();

        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Products are still displayed.");

    }
    
    @Test(priority = 35)
    public void verifyCartBadgeAfterAddingOneProduct() {

        navigateToCartWithProduct();

        Assert.assertEquals(
                cartPage.getCartBadgeCount(),
                "1",
                "Cart badge count is incorrect.");

    }
    
    @Test(priority = 36)
    public void verifyCartBadgeAfterAddingAllProducts() {

        int expectedProducts = navigateToCartWithAllProducts();

        Assert.assertEquals(
        		cartPage.getCartBadgeCount(),
                String.valueOf(expectedProducts),
                "Cart badge count is incorrect.");

    }
    
    @Test(priority = 37)
    public void verifyCartBadgeAfterRemovingOneProduct() {

        int expectedProducts = navigateToCartWithAllProducts();

        cartPage.clickFirstRemoveButton();

        cartPage.confirmRemove();

        Assert.assertEquals(
        		cartPage.getCartBadgeCount(),
                String.valueOf(expectedProducts - 1),
                "Cart badge count did not decrease.");

    }
    
    @Test(priority = 38)
    public void verifyCartBadgeAfterRemovingAllProducts() {

        navigateToCartWithAllProducts();

        cartPage.removeAllProducts();

        Assert.assertTrue(
                cartPage.isCartBadgeHidden(),
                "Cart badge is still displayed after removing all products.");

    }
 

}
