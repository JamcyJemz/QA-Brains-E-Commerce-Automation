package com.qabrains.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.page.CartPage;
import com.qabrains.page.CheckoutCompletePage;
import com.qabrains.page.CheckoutInformationPage;
import com.qabrains.page.CheckoutOverviewPage;
import com.qabrains.page.HeaderPage;
import com.qabrains.page.HomePage;
import com.qabrains.page.ProductDetailsPage;

public class CheckoutOverviewTests extends BaseClass {
	
    private HomePage homePage;
    private ProductDetailsPage productDetailsPage;
    private CartPage cartPage;
    private HeaderPage headerPage;
    private CheckoutInformationPage checkoutInformationPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;


    //=================================================
    // Initialization
    //=================================================

    @BeforeMethod
    public void initialize() {

        homePage = new HomePage(driver);

        productDetailsPage =
                new ProductDetailsPage(driver);

        cartPage = new CartPage(driver);

        headerPage = new HeaderPage(driver);

        checkoutInformationPage =
                new CheckoutInformationPage(driver);

        checkoutOverviewPage =
                new CheckoutOverviewPage(driver);
        
        checkoutCompletePage =
                new CheckoutCompletePage(driver);
    }


    //=================================================
    // Navigate to Checkout Overview
    //=================================================

    private void navigateToCheckoutOverview() {

        // Login
        loginToApplication();

        // Products page
        homePage.waitForProductsPage();

        // Select first product
        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        // Add product to cart
        productDetailsPage.clickAddToCart();

        productDetailsPage.waitForSuccessToastToDisappear();

        // Back to products
        productDetailsPage.clickBackToProducts();

        homePage.waitForProductsPage();

        // Open cart
        headerPage.clickCart();

        cartPage.waitForCartPage();

        // Checkout
        cartPage.clickCheckout();

        checkoutInformationPage
                .waitForCheckoutInformationPage();

        // Enter valid information
        checkoutInformationPage.enterCheckoutInformation(
                "John",
                "Smith",
                "560001"
        );

        // Continue
        checkoutInformationPage.clickContinueOverview();

        // Wait for Overview
        checkoutOverviewPage.waitForOverviewPage();
    }


    @Test(priority = 1)
    public void verifyCheckoutOverviewPageDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertTrue(
                checkoutOverviewPage.isOverviewPageDisplayed(),
                "Checkout Overview page is not displayed."
        );
    }

    @Test(priority = 2)
    public void verifyProductImageDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertTrue(
                checkoutOverviewPage.isProductImageDisplayed(),
                "Product image is not displayed on Checkout Overview."
        );
    }


    @Test(priority = 3)
    public void verifyProductNameDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertFalse(
                checkoutOverviewPage.getProductName().isBlank(),
                "Product name is not displayed."
        );
    }


    @Test(priority = 4)
    public void verifyProductQuantityDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertEquals(
                checkoutOverviewPage.getQuantity(),
                "1",
                "Incorrect product quantity."
        );
    }


    @Test(priority = 5)
    public void verifyProductPriceDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertFalse(
                checkoutOverviewPage.getPrice().isBlank(),
                "Product price is not displayed."
        );
    }

    @Test(priority = 6)
    public void verifyProductTotalDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertFalse(
                checkoutOverviewPage.getTotal().isBlank(),
                "Product total is not displayed."
        );
    }


    @Test(priority = 7)
    public void verifyPaymentInformationDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertEquals(
                checkoutOverviewPage.getPaymentInformation(),
                "SampleCard #43287",
                "Incorrect payment information."
        );
    }

    @Test(priority = 8)
    public void verifyShippingInformationDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertEquals(
                checkoutOverviewPage.getShippingInformation(),
                "Free Express Delivery",
                "Incorrect shipping information."
        );
    }

    @Test(priority = 9)
    public void verifyPriceSummaryDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertTrue(
                checkoutOverviewPage.getItemTotal()
                        .startsWith("Item Total"),
                "Item Total is not displayed."
        );

        Assert.assertTrue(
                checkoutOverviewPage.getTax()
                        .startsWith("Tax"),
                "Tax is not displayed."
        );

        Assert.assertTrue(
                checkoutOverviewPage.getGrandTotal()
                        .startsWith("Total"),
                "Grand Total is not displayed."
        );
    }


    @Test(priority = 10)
    public void verifyCancelButtonDisplayed() {

        navigateToCheckoutOverview();

        Assert.assertTrue(
                checkoutOverviewPage.isCancelButtonDisplayed(),
                "Cancel button is not displayed."
        );
    }


    @Test(priority = 11)
    public void verifyFinishButtonDisplayedAndEnabled() {

        navigateToCheckoutOverview();

        Assert.assertTrue(
                checkoutOverviewPage.isFinishButtonDisplayed(),
                "Finish button is not displayed."
        );

        Assert.assertTrue(
                checkoutOverviewPage.isFinishButtonEnabled(),
                "Finish button is not enabled."
        );
    }


    @Test(priority = 12)
    public void verifyFinishCompletesCheckout() {

        navigateToCheckoutOverview();

        checkoutOverviewPage.clickFinish();

        Assert.assertTrue(
                checkoutCompletePage.isCheckoutCompletePageDisplayed(),
                "Checkout Complete page is not displayed."
        );
    }

}
