package com.qabrains.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class CheckoutCompletePage {
	
	private WaitUtils waitUtils;
    private BrowserUtils browserUtils;


    //=================================================
    // Constructor
    //=================================================

    public CheckoutCompletePage(WebDriver driver) {

        waitUtils = new WaitUtils(driver);

        browserUtils = new BrowserUtils(driver);
    }


    //=================================================
    // Locators
    //=================================================

    // Heading
    private By completeHeading =
            By.xpath("//h3[normalize-space()='Checkout: Complete!']");


    // Thank You Message
    private By thankYouMessage =
            By.xpath("//h3[normalize-space()='Thank you for your order!']");


    // Order Description
    private By orderDescription =
            By.xpath("//h3[normalize-space()='Thank you for your order!']/following-sibling::p");


    // Continue Shopping
    private By continueShoppingButton =
            By.xpath("//button[.//span[normalize-space()='Continue Shopping']]");


    //=================================================
    // Page Validation
    //=================================================

    public boolean isCheckoutCompletePageDisplayed() {

        return waitUtils
                .waitForVisibility(completeHeading)
                .isDisplayed();
    }


    public void waitForCheckoutCompletePage() {

        waitUtils.waitForVisibility(completeHeading);
    }


    //=================================================
    // Confirmation Message
    //=================================================

    public String getThankYouMessage() {

        return waitUtils
                .waitForVisibility(thankYouMessage)
                .getText()
                .trim();
    }


    public String getOrderDescription() {

        return waitUtils
                .waitForVisibility(orderDescription)
                .getText()
                .trim();
    }


    //=================================================
    // Continue Shopping
    //=================================================

    public boolean isContinueShoppingDisplayed() {

        return waitUtils
                .waitForVisibility(continueShoppingButton)
                .isDisplayed();
    }


    public boolean isContinueShoppingEnabled() {

        return waitUtils
                .waitForVisibility(continueShoppingButton)
                .isEnabled();
    }


    public void clickContinueShopping() {

        WebElement button =
                waitUtils.waitForClickable(continueShoppingButton);

        browserUtils.clickElement(button);
    }

}
