package com.qabrains.page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qabrains.utils.WaitUtils;

public class ProductDetailsPage {
	
	WebDriver driver;
    WaitUtils waitUtils;

    //==================== Locators ====================//

    private By backToProducts = By.xpath("//button[normalize-space()='Back to Products']");     
    private By productName = By.tagName("h1");    
    private By productDescription = By.xpath("//h1/following-sibling::p[1]");
    private By productPrice = By.xpath("//h1/following-sibling::div[1]");    

    private By quantityLabel = By.xpath("//h2[normalize-space()='Quantity']");
    private By quantityTextbox = By.xpath("//input[@readonly]");  

    private By plusButton = By.xpath("//button[normalize-space()='+']");      
    private By minusButton = By.xpath("//button[normalize-space()='−']");      

    private By addToCartButton = By.xpath("//button[normalize-space()='Add to cart']");
    private By wishlistIcon = By.xpath("//span[@role='button']");   
    
    private By wishlistButton = By.xpath("//span[@role='button']/button");
    private By addedToFavoritesToast = By.xpath("//div[@data-title='' and text()='Added to favorites']");

    private By removedFromFavoritesToast = By.xpath("//div[@data-title='' and text()='Removed from favorites']");
    
    private By successToast = By.xpath("//div[text()='Added to cart']");
    
    
    //==================== Constructor ====================//

    public ProductDetailsPage(WebDriver driver) {

        this.driver = driver;
        waitUtils = new WaitUtils(driver);

    }
    
    //==================== URL ====================//
    
    public String getCurrentUrl() {

        return driver.getCurrentUrl();

    }

    //==================== Navigation ====================//

    public void clickBackToProducts() {

    	waitUtils.waitForClickable(backToProducts).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/ecommerce"));

    }

    //==================== Get Product Details ====================//

    public String getProductName() {

        return waitUtils.waitForVisibility(productName).getText();

    }

    public String getProductDescription() {

        return waitUtils.waitForVisibility(productDescription).getText();

    }

    public String getProductPrice() {

        return waitUtils.waitForVisibility(productPrice).getText();

    }
    
    public void waitForProductDetailsPage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.urlContains("product-details"));
    }

    //==================== Quantity ====================//

    public String getQuantity() {

        return waitUtils.waitForVisibility(quantityTextbox).getAttribute("value");

    }

    public void clickPlusButton() {

        waitUtils.waitForClickable(plusButton).click();

    }

    public void clickMinusButton() {

        waitUtils.waitForClickable(minusButton).click();

    }
    
    public boolean isQuantityReadOnly() {

        return waitUtils.waitForVisibility(quantityTextbox)
                .getAttribute("readonly") != null;

    }
    public boolean isQuantityLabelDisplayed() {

        return waitUtils.waitForVisibility(quantityLabel).isDisplayed();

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

    //==================== Cart ====================//

    public void clickAddToCart() {

        waitUtils.waitForClickable(addToCartButton).click();

    }
    
    public boolean isAddToCartEnabled() {

        return waitUtils.waitForClickable(addToCartButton).isEnabled();

    }
    
    public boolean isSuccessToastDisplayed() {

        return waitUtils.waitForVisibility(successToast).isDisplayed();

    }
    
    public void waitForSuccessToastToDisappear() {

        waitUtils.waitForInvisibility(successToast);

    }

    //==================== Wishlist ====================//

    public void clickWishlist() {

        waitUtils.waitForClickable(wishlistButton).click();

    }
    
    public boolean isWishlistEnabled() {

        return waitUtils.waitForClickable(wishlistButton).isEnabled();

    }
    
    public String getAddedToFavoritesMessage() {

        return waitUtils.waitForVisibility(addedToFavoritesToast)
                        .getText();

    }
    
    public String getRemovedFromFavoritesMessage() {

        return waitUtils.waitForVisibility(removedFromFavoritesToast)
                        .getText();

    }
    
    public void waitForAddedToastToDisappear() {

        waitUtils.waitForInvisibility(addedToFavoritesToast);

    }
    
    public void waitForRemovedToastToDisappear() {

        waitUtils.waitForInvisibility(removedFromFavoritesToast);

    }

    //==================== Display Validation ====================//

    public boolean isProductNameDisplayed() {

        return waitUtils.waitForVisibility(productName).isDisplayed();

    }

    public boolean isDescriptionDisplayed() {

        return waitUtils.waitForVisibility(productDescription).isDisplayed();

    }

    public boolean isPriceDisplayed() {

        return waitUtils.waitForVisibility(productPrice).isDisplayed();

    }

    public boolean isQuantityDisplayed() {

        return waitUtils.waitForVisibility(quantityTextbox).isDisplayed();

    }

    public boolean isAddToCartDisplayed() {

        return waitUtils.waitForVisibility(addToCartButton).isDisplayed();

    }

    public boolean isWishlistDisplayed() {

        return waitUtils.waitForVisibility(wishlistIcon).isDisplayed();

    }

    public boolean isBackToProductsDisplayed() {

        return waitUtils.waitForVisibility(backToProducts).isDisplayed();

    }

}
