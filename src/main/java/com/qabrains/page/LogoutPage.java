package com.qabrains.page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class LogoutPage {
	
    private WaitUtils waitUtils;
    private BrowserUtils browserUtils;

    //=================================================
    // Constructor
    //=================================================

    public LogoutPage(WebDriver driver) {

        waitUtils = new WaitUtils(driver);

        browserUtils = new BrowserUtils(driver);
    }


    //=================================================
    // Logout Page Locators
    //=================================================

    // Profile / User button
    private By profileButton =
    		 By.xpath("//button[@aria-haspopup='menu' and @data-slot='dropdown-menu-trigger']");


    // Logout option from profile menu
    private By logoutButton =
            By.xpath("//button[@aria-haspopup='dialog' and @data-slot='dialog-trigger']");


    // Logout confirmation button
    private By confirmLogoutButton =
    		 By.xpath("//button[@data-slot='dialog-close' and text()='Logout']");   


    //=================================================
    // Profile Button
    //=================================================

    public boolean isProfileButtonDisplayed() {

        return waitUtils
                .waitForVisibility(profileButton)
                .isDisplayed();
    }


    public boolean isProfileButtonEnabled() {

        return waitUtils
                .waitForVisibility(profileButton)
                .isEnabled();
    }


    public void clickProfileButton() {

        WebElement button =
                waitUtils.waitForClickable(profileButton);

       button.click();
    }


    //=================================================
    // Logout Option
    //=================================================

    public boolean isLogoutDisplayed() {

        return waitUtils
                .waitForVisibility(logoutButton)
                .isDisplayed();
    }


    public boolean isLogoutEnabled() {

        return waitUtils
                .waitForVisibility(logoutButton)
                .isEnabled();
    }


    public void clickLogout() {

        WebElement button =
                waitUtils.waitForClickable(logoutButton);

        browserUtils.clickUsingActions(button);
    }


    //=================================================
    // Logout Confirmation
    //=================================================

    public boolean isConfirmLogoutDisplayed() {

        return waitUtils
                .waitForVisibility(confirmLogoutButton)
                .isDisplayed();
    }


    public boolean isConfirmLogoutEnabled() {

        return waitUtils
                .waitForVisibility(confirmLogoutButton)
                .isEnabled();
    }


    public void clickConfirmLogout() {

        WebElement button =
                waitUtils.waitForClickable(confirmLogoutButton);

        browserUtils.clickUsingActions(button);
        
        
    }
   
    
  //=================================================
 // Keyboard Navigation Logout
 //=================================================

    public void logoutUsingKeyboard() {

        WebElement profile =
                waitUtils.waitForVisibility(profileButton);

        profile.sendKeys(Keys.TAB);
        profile.sendKeys(Keys.ENTER);
    }


    //=================================================
    // Complete Logout
    //=================================================

    public void logout() {

        clickProfileButton();

        clickLogout();

        clickConfirmLogout();
    }


}
