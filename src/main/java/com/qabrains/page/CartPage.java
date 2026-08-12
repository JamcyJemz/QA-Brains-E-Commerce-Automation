package com.qabrains.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class CartPage {
	
	WebDriver driver;
    WaitUtils waitUtils;
    BrowserUtils browserUtils;
    
  //==================== Constructor ====================//

    public CartPage(WebDriver driver) {

        this.driver = driver;
        waitUtils = new WaitUtils(driver);
        browserUtils = new BrowserUtils(driver);

    }

    //==================== Locators ====================//

    // Cart Page
    private By cartTitle = 
    		By.xpath("//h3[normalize-space()='Your Cart']");

    // Product Details
    private By productCards = 
    		By.xpath("//button[normalize-space()='Remove']/ancestor::div[contains(@class,'justify-between')]");
    
    private By productImages =
   		By.xpath("//button[normalize-space()='Remove']/ancestor::div[contains(@class,'justify-between')]//img");

    private By productNameElements =
    		 By.xpath("//button[normalize-space()='Remove']/ancestor::div[contains(@class,'justify-between')]//h3");

    // Quantity
    private By quantityLabels=
    		By.xpath("//p[normalize-space()='Quantity']");

    private By quantityTextboxes =
            By.xpath("//p[normalize-space()='Quantity']/following-sibling::div/span");
    
    private By plusButtons =
    		By.xpath("//p[normalize-space()='Quantity']/following-sibling::div/button[2]");
    
    private By minusButtons =
    		By.xpath("//p[normalize-space()='Quantity']/following-sibling::div/button[1]");

    // Price
    private By priceLabels =
    		By.xpath("//p[normalize-space()='Price']");
    
    private By unitPrices =
    		 By.xpath("//p[normalize-space()='Price']/following-sibling::p");
    
    private By totalLabels =
    		   By.xpath("//p[normalize-space()='Total']");
    
    private By totalPrices =
    		  By.xpath("//p[normalize-space()='Total']/following-sibling::p");

    // Remove
    private By removeButtons =
    	    By.xpath("//div[contains(@class,'justify-between')]//button[normalize-space()='Remove']");

    // Continue Shopping
    private By continueShoppingButton =
    		 By.xpath("//span[normalize-space()='Continue Shopping']/parent::button");
    
 // Confirmation Dialog
    private By confirmRemoveButton =
            By.cssSelector("button[data-slot='dialog-close'].bg-red-500");

    private By cancelRemoveButton =
            By.cssSelector("button.bg-gray-200[data-slot='dialog-close']");
    
    private By emptyCartMessage =
            By.xpath("//h1[normalize-space()='Your cart is empty.']");
    
    private By cartBadge =
            By.xpath("//span[contains(@class,'bg-qa-clr')]");
    
 // Checkout
    private By checkoutButton =
            By.xpath("//button[.//span[normalize-space()='Checkout']]");
    
  //==================== Navigation ====================//

    public void waitForCartPage() {

        waitUtils.waitForURLContains("/cart");

    }

    public boolean isCartPageDisplayed() {

        return waitUtils.waitForVisibility(cartTitle).isDisplayed();

    }
    
  //==================== Display Validation ====================//

    public boolean isCartTitleDisplayed() {

        return waitUtils.waitForVisibility(cartTitle).isDisplayed();

    }
    
    public boolean isProductDisplayed() {

        return waitUtils.waitForVisibility(productCards).isDisplayed();

    }
    
    public boolean isProductImageDisplayed() {

        return waitUtils.waitForVisibility(productImages).isDisplayed();

    }
    
    public boolean isProductNameDisplayed() {

        return waitUtils.waitForVisibility(productNameElements).isDisplayed();

    }
    
    public boolean isQuantityLabelDisplayed() {

        return waitUtils.waitForVisibility(quantityLabels).isDisplayed();

    }
    
    public boolean isPriceLabelDisplayed() {

        return waitUtils.waitForVisibility(priceLabels).isDisplayed();

    }
    
    public boolean isTotalLabelDisplayed() {

        return waitUtils.waitForVisibility(totalLabels).isDisplayed();

    }
    
    public boolean isRemoveButtonDisplayed() {

        return waitUtils.waitForVisibility(removeButtons).isDisplayed();

    }
    
    public boolean isContinueShoppingDisplayed() {

        return waitUtils.waitForVisibility(continueShoppingButton).isDisplayed();

    }
    
  //==================== Quantity ====================//

    public String getQuantity() {

        return waitUtils.waitForVisibility(quantityTextboxes).getText();

    }

    public void clickPlusButton() {

        waitUtils.waitForClickable(plusButtons).click();

    }

    public void clickMinusButton() {

        waitUtils.waitForClickable(minusButtons).click();

    }

    public void clickPlusButton(int count) {

        for (int i = 0; i < count; i++) {

            clickPlusButton();

        }

    }

    public void clickMinusButton(int count) {

        for (int i = 0; i < count; i++) {

            clickMinusButton();

        }

    }

    public boolean isPlusButtonDisplayed() {

        return waitUtils.waitForVisibility(plusButtons).isDisplayed();

    }

    public boolean isMinusButtonDisplayed() {

        return waitUtils.waitForVisibility(minusButtons).isDisplayed();

    }
    
  //==================== Price & Total Validation ====================//
    
    public String getUnitPrice() {

        return waitUtils.waitForVisibility(unitPrices).getText();

    }
    
    public String getTotalPrice() {

        return waitUtils.waitForVisibility(totalPrices).getText();

    }
    
    public double getUnitPriceValue() {

        String price = getUnitPrice().replace("$", "").trim();

        return Double.parseDouble(price);

    }
    
    public double getTotalPriceValue() {

        String total = getTotalPrice().replace("$", "").trim();

        return Double.parseDouble(total);

    }
    
  //==================== Remove ====================//

    public void clickRemoveButton(int index) {

    	WebElement removeButton =
                driver.findElements(removeButtons).get(index);

        waitUtils.waitForClickable(removeButton);

        browserUtils.clickElement(removeButton);
    }
    
    public void clickFirstRemoveButton() {

        clickRemoveButton(0);

    }
    
    public void clickLastRemoveButton() {

        int lastIndex = driver.findElements(removeButtons).size() - 1;

        clickRemoveButton(lastIndex);

    }
    
    public void clickMiddleRemoveButton() {

        int middleIndex = driver.findElements(removeButtons).size() / 2;

        clickRemoveButton(middleIndex);

    }
    
    public void removeAllProducts() {

        while (!driver.findElements(removeButtons).isEmpty()) {

            clickFirstRemoveButton();
            confirmRemove();

        }

    }
    
  //==================== Remove Confirmation ====================//

    public void confirmRemove() {

        waitUtils.waitForClickable(confirmRemoveButton).click();

    }

    public void cancelRemove() {

        waitUtils.waitForClickable(cancelRemoveButton).click();

    }
    
  //==================== Continue Shopping ====================//

    public void clickContinueShopping() {

        waitUtils.waitForClickable(continueShoppingButton).click();

    }
    
  //==================== Empty Cart ====================//

    public boolean isEmptyCartMessageDisplayed() {

        return waitUtils.waitForVisibility(emptyCartMessage).isDisplayed();

    }

    public boolean isCartEmpty() {

        return driver.findElements(productCards).isEmpty();

    }
    
  //==================== Cart Badge ====================//
    
    public String getCartBadgeCount() {

        return waitUtils.waitForVisibility(cartBadge).getText();

    }
    
    public boolean isCartBadgeDisplayed() {

        return !driver.findElements(cartBadge).isEmpty();

    }
    public boolean isCartBadgeHidden() {

        return driver.findElements(cartBadge).isEmpty();

    }
    
  //==================== CheckOut ====================//
    
    public boolean isCheckoutButtonDisplayed() {

        return waitUtils
                .waitForVisibility(checkoutButton)
                .isDisplayed();
    }


    public boolean isCheckoutButtonEnabled() {

        return waitUtils
                .waitForVisibility(checkoutButton)
                .isEnabled();
    }


    public void clickCheckout() {

    	WebElement button =
                waitUtils.waitForClickable(checkoutButton);

        button.click();
    }
   
  //==================== Helper ====================//

    public int getProductCount() {

        return driver.findElements(productCards).size();

    }
    
    public int getProductImageCount() {

        return driver.findElements(productImages).size();

    }

    public int getProductNameCount() {

        return driver.findElements(productNameElements).size();

    }

    public int getQuantityLabelCount() {

        return driver.findElements(quantityLabels).size();

    }

    public int getPriceLabelCount() {

        return driver.findElements(priceLabels).size();

    }

    public int getTotalLabelCount() {

        return driver.findElements(totalLabels).size();

    }

    public int getRemoveButtonCount() {

        return driver.findElements(removeButtons).size();

    }

}
