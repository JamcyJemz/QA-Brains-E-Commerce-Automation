package com.qabrains.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class HeaderPage {
	
    private final WaitUtils waitUtils;
    private final BrowserUtils browserUtils;

    public HeaderPage(WebDriver driver) {
    	
        this.waitUtils = new WaitUtils(driver);
        this.browserUtils = new BrowserUtils(driver);
    }

    //=================================================
    // Locators
    //=================================================

    private By logo = By.cssSelector("a[href='/ecommerce']");

    private By cartIcon = By.xpath("//span[@role='button']");

    private By profileIcon = By.xpath("//button[@aria-haspopup='menu']");

    //=================================================
    // Reusable Method
    //=================================================

    private WebElement getElement(By locator) {

        return waitUtils.waitForVisibility(locator);
    }

    //=================================================
    // Visibility Methods
    //=================================================

    public boolean isLogoDisplayed() {

        return getElement(logo).isDisplayed();
    }

    public boolean isCartDisplayed() {

        return getElement(cartIcon).isDisplayed();
    }

    public boolean isProfileDisplayed() {

        return getElement(profileIcon).isDisplayed();
    }

    //=================================================
    // Validation Methods
    //=================================================

    public boolean isProfileDropdownExpanded() {

        WebElement profile = getElement(profileIcon);

        String expanded = profile.getAttribute("aria-expanded");

        return "true".equalsIgnoreCase(expanded);
    }

    //=================================================
    // Click Methods
    //=================================================

    public void clickLogo() {

    	 waitUtils.clickElement(logo);

    }

    public void clickCart() {

        WebElement cart = waitUtils.waitForVisibility(cartIcon);

        browserUtils.clickElement(cart);
    }

    public void clickProfile() {

    	waitUtils.waitForClickable(profileIcon).click();
    }
}
