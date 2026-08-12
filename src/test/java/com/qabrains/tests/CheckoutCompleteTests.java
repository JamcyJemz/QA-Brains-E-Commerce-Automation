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

public class CheckoutCompleteTests extends BaseClass {
	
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
    // Navigate to Checkout Complete
    //=================================================

    private void navigateToCheckoutComplete() {

        // Login
        loginToApplication();

        // Products
        homePage.waitForProductsPage();

        // Select product
        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        // Add to cart
        productDetailsPage.clickAddToCart();

        productDetailsPage.waitForSuccessToastToDisappear();

        // Back to products
        productDetailsPage.clickBackToProducts();

        homePage.waitForProductsPage();

        // Cart
        headerPage.clickCart();

        cartPage.waitForCartPage();

        // Checkout
        cartPage.clickCheckout();

        checkoutInformationPage
                .waitForCheckoutInformationPage();

        // Enter checkout information
        checkoutInformationPage.enterCheckoutInformation(
                "John",
                "Smith",
                "560001"
        );

        // Continue
        checkoutInformationPage.clickContinueOverview();

        checkoutOverviewPage.waitForOverviewPage();

        // Finish
        checkoutOverviewPage.clickFinish();

        // Wait for complete page
        checkoutCompletePage
                .waitForCheckoutCompletePage();
    }

    @Test(priority = 1)
    public void verifyCheckoutCompletePageDisplayed() {

        navigateToCheckoutComplete();

        Assert.assertTrue(
                checkoutCompletePage
                        .isCheckoutCompletePageDisplayed(),
                "Checkout Complete page is not displayed."
        );
    }

    @Test(priority = 2)
    public void verifyThankYouMessageDisplayed() {

        navigateToCheckoutComplete();

        String actualMessage =
                checkoutCompletePage.getThankYouMessage().trim();

        String expectedMessage =
                "Thank you for your order!";

        Assert.assertEquals(
                actualMessage.toLowerCase(),
                expectedMessage.toLowerCase(),
                "Incorrect order confirmation message."
        );
    }

    @Test(priority = 3)
    public void verifyOrderConfirmationDescriptionDisplayed() {

        navigateToCheckoutComplete();

        Assert.assertEquals(
                checkoutCompletePage.getOrderDescription(),
                "Your order has been dispatched, and will arrive just as fast as the pony can get there!",
                "Incorrect order confirmation description."
        );
    }

    @Test(priority = 4)
    public void verifyContinueShoppingButtonDisplayedAndEnabled() {

        navigateToCheckoutComplete();

        Assert.assertTrue(
                checkoutCompletePage
                        .isContinueShoppingDisplayed(),
                "Continue Shopping button is not displayed."
        );

        Assert.assertTrue(
                checkoutCompletePage
                        .isContinueShoppingEnabled(),
                "Continue Shopping button is not enabled."
        );
    }

    @Test(priority = 5)
    public void verifyContinueShoppingNavigatesToProducts() throws InterruptedException {

        navigateToCheckoutComplete();

        checkoutCompletePage
                .clickContinueShopping();

        homePage.waitForProductsPage();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("ecommerce"),
                "Continue Shopping did not navigate to Products page."
        );
    }

}
