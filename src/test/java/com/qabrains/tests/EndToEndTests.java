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

public class EndToEndTests extends BaseClass {

	private HomePage homePage;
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

        cartPage =
                new CartPage(driver);

        headerPage =
                new HeaderPage(driver);

        checkoutInformationPage =
                new CheckoutInformationPage(driver);

        checkoutOverviewPage =
                new CheckoutOverviewPage(driver);

        checkoutCompletePage =
                new CheckoutCompletePage(driver);
    }


    //=================================================
    // E2E - Multiple Products Purchase Flow
    //=================================================

    @Test(priority = 1)
    public void verifyMultipleProductsPurchaseFlow() {


        //=================================================
        // 1. Login
        //=================================================

        loginToApplication();

        homePage.waitForProductsPage();


        //=================================================
        // 2. Add Product 1 to Cart
        //=================================================

        homePage.clickAddToCartButton(0);

        homePage.waitForSuccessToastToDisappear();

        Assert.assertTrue(
                homePage.isProductAddedToCart(0),
                "Product 1 was not added to Cart."
        );


        //=================================================
        // 3. Add Product 2 to Cart
        //=================================================

        homePage.clickAddToCartButton(1);

        homePage.waitForSuccessToastToDisappear();

        Assert.assertTrue(
                homePage.isProductAddedToCart(1),
                "Product 2 was not added to Cart."
        );


        //=================================================
        // 4. Open Cart
        //=================================================

        headerPage.clickCart();

        cartPage.waitForCartPage();


        //=================================================
        // 5. Verify Cart
        //=================================================

        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page is not displayed."
        );

        Assert.assertEquals(
                cartPage.getProductCount(),
                2,
                "Incorrect number of products in Cart."
        );

        Assert.assertEquals(
                cartPage.getProductImageCount(),
                2,
                "Incorrect number of product images in Cart."
        );

        Assert.assertEquals(
                cartPage.getProductNameCount(),
                2,
                "Incorrect number of product names in Cart."
        );


        //=================================================
        // 6. Verify Quantity
        //=================================================

        Assert.assertEquals(
                cartPage.getQuantity(),
                "1",
                "Incorrect initial quantity."
        );


        //=================================================
        // 7. Increase Quantity
        //=================================================

        cartPage.clickPlusButton();

        Assert.assertEquals(
                cartPage.getQuantity(),
                "2",
                "Product quantity did not increase to 2."
        );


        //=================================================
        // 8. Verify Price and Total
        //=================================================

        Assert.assertFalse(
                cartPage.getUnitPrice().isBlank(),
                "Product unit price is not displayed."
        );

        Assert.assertFalse(
                cartPage.getTotalPrice().isBlank(),
                "Product total is not displayed."
        );


        //=================================================
        // 9. Verify Checkout Button
        //=================================================

        Assert.assertTrue(
                cartPage.isCheckoutButtonDisplayed(),
                "Checkout button is not displayed."
        );

        Assert.assertTrue(
                cartPage.isCheckoutButtonEnabled(),
                "Checkout button is not enabled."
        );


        //=================================================
        // 10. Proceed to Checkout
        //=================================================

        cartPage.clickCheckout();

        checkoutInformationPage
                .waitForCheckoutInformationPage();


        //=================================================
        // 11. Enter Customer Information
        //=================================================

        checkoutInformationPage.enterCheckoutInformation(
                "John",
                "Smith",
                "560001"
        );


        //=================================================
        // 12. Continue to Checkout Overview
        //=================================================

        checkoutInformationPage.clickContinueOverview();

        checkoutOverviewPage.waitForOverviewPage();


        //=================================================
        // 13. Verify Checkout Overview
        //=================================================

        Assert.assertTrue(
                checkoutOverviewPage.isOverviewPageDisplayed(),
                "Checkout Overview page is not displayed."
        );


        //=================================================
        // 14. Verify Product Details
        //=================================================

        Assert.assertTrue(
                checkoutOverviewPage.isProductImageDisplayed(),
                "Product image is not displayed on Overview."
        );

        Assert.assertFalse(
                checkoutOverviewPage.getProductName().isBlank(),
                "Product name is not displayed on Overview."
        );


        //=================================================
        // 15. Verify Quantity
        //=================================================

        Assert.assertEquals(
                checkoutOverviewPage.getQuantity(),
                "2",
                "Incorrect quantity displayed on Checkout Overview."
        );


        //=================================================
        // 16. Verify Price and Total
        //=================================================

        Assert.assertFalse(
                checkoutOverviewPage.getPrice().isBlank(),
                "Product price is not displayed on Overview."
        );

        Assert.assertFalse(
                checkoutOverviewPage.getTotal().isBlank(),
                "Product total is not displayed on Overview."
        );


        //=================================================
        // 17. Verify Payment Information
        //=================================================

        Assert.assertEquals(
                checkoutOverviewPage.getPaymentInformation(),
                "SampleCard #43287",
                "Incorrect payment information."
        );


        //=================================================
        // 18. Verify Shipping Information
        //=================================================

        Assert.assertEquals(
                checkoutOverviewPage.getShippingInformation(),
                "Free Express Delivery",
                "Incorrect shipping information."
        );


        //=================================================
        // 19. Verify Price Summary
        //=================================================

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


        //=================================================
        // 20. Verify Finish Button
        //=================================================

        Assert.assertTrue(
                checkoutOverviewPage.isFinishButtonDisplayed(),
                "Finish button is not displayed."
        );

        Assert.assertTrue(
                checkoutOverviewPage.isFinishButtonEnabled(),
                "Finish button is not enabled."
        );


        //=================================================
        // 21. Complete Order
        //=================================================

        checkoutOverviewPage.clickFinish();

        checkoutCompletePage.waitForCheckoutCompletePage();


        //=================================================
        // 22. Verify Checkout Complete
        //=================================================

        Assert.assertTrue(
                checkoutCompletePage.isCheckoutCompletePageDisplayed(),
                "Checkout Complete page is not displayed."
        );


        //=================================================
        // 23. Verify Thank You Message
        //=================================================

        Assert.assertEquals(
                checkoutCompletePage
                        .getThankYouMessage()
                        .trim()
                        .toUpperCase(),
                "THANK YOU FOR YOUR ORDER!",
                "Incorrect order confirmation message."
        );


        //=================================================
        // 24. Verify Order Description
        //=================================================

        Assert.assertFalse(
                checkoutCompletePage
                        .getOrderDescription()
                        .isBlank(),
                "Order description is not displayed."
        );
    }
}