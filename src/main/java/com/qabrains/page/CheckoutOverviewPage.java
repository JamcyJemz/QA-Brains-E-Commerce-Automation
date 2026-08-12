package com.qabrains.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class CheckoutOverviewPage {
	
	private WaitUtils waitUtils;
    private BrowserUtils browserUtils;


    //=================================================
    // Constructor
    //=================================================

    public CheckoutOverviewPage(WebDriver driver) {

        waitUtils = new WaitUtils(driver);

        browserUtils = new BrowserUtils(driver);
    }


    //=================================================
    // Locators
    //=================================================

    // Heading
    private By overviewHeading =
            By.xpath("//h3[normalize-space()='Checkout: Overview']");


    // Product Image
    private By productImage =
            By.xpath("//p[normalize-space()='Product Details']/following-sibling::div//img");


    // Product Name
    private By productName =
            By.xpath("//p[normalize-space()='Product Details']/parent::div/following-sibling::div//h3");


    // Quantity
    private By quantity =
            By.xpath("//p[normalize-space()='Quantity']/following-sibling::div//span");


    // Price
    private By price =
            By.xpath("//p[normalize-space()='Price']/following-sibling::p");


    // Total
    private By total =
            By.xpath("//p[normalize-space()='Total']/following-sibling::p");


    // Payment Information
    private By paymentInformation =
            By.xpath("//h4[normalize-space()='Payment Information:']/following-sibling::p");


    // Shipping Information
    private By shippingInformation =
            By.xpath("//h4[normalize-space()='Shipping Information:']/following-sibling::p");


 // Item Total
    private By itemTotal =
            By.xpath("//h4[normalize-space()='Price Total:']/following-sibling::p[contains(normalize-space(),'Item Total')]");

    // Tax
    private By tax =
            By.xpath("//h4[normalize-space()='Price Total:']/following-sibling::p[starts-with(normalize-space(),'Tax :')]");

    // Grand Total
    private By grandTotal =
            By.xpath("//h4[normalize-space()='Price Total:']/following-sibling::p[starts-with(normalize-space(),'Total :')]");


    // Cancel
    private By cancelButton =
            By.xpath("//button[.//span[normalize-space()='Cancel']]");


    // Finish
    private By finishButton =
            By.xpath("//button[.//span[normalize-space()='Finish']]");
    


    //=================================================
    // Page Validation
    //=================================================

    public boolean isOverviewPageDisplayed() {

        return waitUtils
                .waitForVisibility(overviewHeading)
                .isDisplayed();
    }


    public void waitForOverviewPage() {

        waitUtils.waitForVisibility(overviewHeading);
    }


    //=================================================
    // Product Details
    //=================================================

    public boolean isProductImageDisplayed() {

        return waitUtils
                .waitForVisibility(productImage)
                .isDisplayed();
    }


    public String getProductName() {

        return waitUtils
                .waitForVisibility(productName)
                .getText()
                .trim();
    }


    public String getQuantity() {

        return waitUtils
                .waitForVisibility(quantity)
                .getText()
                .trim();
    }


    public String getPrice() {

        return waitUtils
                .waitForVisibility(price)
                .getText()
                .trim();
    }


    public String getTotal() {

        return waitUtils
                .waitForVisibility(total)
                .getText()
                .trim();
    }


    //=================================================
    // Payment Information
    //=================================================

    public String getPaymentInformation() {

        return waitUtils
                .waitForVisibility(paymentInformation)
                .getText()
                .trim();
    }


    //=================================================
    // Shipping Information
    //=================================================

    public String getShippingInformation() {

        return waitUtils
                .waitForVisibility(shippingInformation)
                .getText()
                .trim();
    }


    //=================================================
    // Price Total
    //=================================================

    public String getItemTotal() {

        return waitUtils
                .waitForVisibility(itemTotal)
                .getText()
                .trim();
    }


    public String getTax() {

        return waitUtils
                .waitForVisibility(tax)
                .getText()
                .trim();
    }


    public String getGrandTotal() {

        return waitUtils
                .waitForVisibility(grandTotal)
                .getText()
                .trim();
    }


    //=================================================
    // Buttons
    //=================================================

    public boolean isCancelButtonDisplayed() {

        return waitUtils
                .waitForVisibility(cancelButton)
                .isDisplayed();
    }


    public boolean isFinishButtonDisplayed() {

        return waitUtils
                .waitForVisibility(finishButton)
                .isDisplayed();
    }


    public boolean isFinishButtonEnabled() {

        return waitUtils
                .waitForVisibility(finishButton)
                .isEnabled();
    }


    public void clickFinish() {

        WebElement button =
                waitUtils.waitForClickable(finishButton);

        browserUtils.clickElement(button);
    }


    public void clickCancel() {

        WebElement button =
                waitUtils.waitForClickable(cancelButton);

        browserUtils.clickUsingActions(button);
    }
  

}
