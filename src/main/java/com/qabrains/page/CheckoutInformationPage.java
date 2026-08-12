package com.qabrains.page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class CheckoutInformationPage {
	
    private WaitUtils waitUtils;
    private BrowserUtils browserUtils;
    
    //=================================================
    // Constructor
    //=================================================

    public CheckoutInformationPage(WebDriver driver) {

        waitUtils = new WaitUtils(driver);

        browserUtils = new BrowserUtils(driver);
    }
    
  //=================================================
    // Locators
    //=================================================

    // Checkout Information Heading
    private By checkoutInformationHeading =
            By.xpath("//h3[normalize-space()='Checkout: Your Information']");


    // Email
    private By emailField =
            By.xpath("//label[normalize-space()='Email']/following-sibling::input");


    // First Name
    private By firstNameField =
            By.xpath("//label[normalize-space()='First Name']/following-sibling::input");


    // Last Name
    private By lastNameField =
            By.xpath("//label[normalize-space()='Last Name']/following-sibling::input");


    // Zip Code
    private By zipCodeField =
            By.xpath("//label[normalize-space()='Zip Code']/following-sibling::input");


    // Continue
    private By continueButton =
            By.xpath("//button[.//span[normalize-space()='Continue']]");


    // Cancel
    private By cancelButton =
            By.xpath("//button[.//span[normalize-space()='Cancel']]");

    
  //=================================================
    // Page Validation
    //=================================================

    public boolean isCheckoutInformationPageDisplayed() {

        return waitUtils
                .waitForVisibility(checkoutInformationHeading)
                .isDisplayed();
    }


    public void waitForCheckoutInformationPage() {
    	
    	  waitUtils.waitForURLContains("checkout");

        waitUtils.waitForVisibility(checkoutInformationHeading);
    }
    
    public void waitForCheckoutOverviewPage() {

        waitUtils.waitForURLContains("checkout-overview");
    }


    //=================================================
    // Email
    //=================================================

    public boolean isEmailDisplayed() {

        return waitUtils
                .waitForVisibility(emailField)
                .isDisplayed();
    }


    public String getEmail() {

        return waitUtils
                .waitForVisibility(emailField)
                .getAttribute("value");
    }


    public boolean isEmailDisabled() {

        return !waitUtils
                .waitForVisibility(emailField)
                .isEnabled();
    }


    //=================================================
    // First Name
    //=================================================

    public boolean isFirstNameDisplayed() {

        return waitUtils
                .waitForVisibility(firstNameField)
                .isDisplayed();
    }


    public boolean isFirstNameEnabled() {

        return waitUtils
                .waitForVisibility(firstNameField)
                .isEnabled();
    }


    public void enterFirstName(String firstName) {

        WebElement field =
                waitUtils.waitForVisibility(firstNameField);

        field.clear();

        field.sendKeys(firstName);
    }


    public String getFirstName() {

        return waitUtils
                .waitForVisibility(firstNameField)
                .getAttribute("value");
    }


    public void clearFirstName() {

        waitUtils
                .waitForVisibility(firstNameField)
                .clear();
    }


    //=================================================
    // Last Name
    //=================================================

    public boolean isLastNameDisplayed() {

        return waitUtils
                .waitForVisibility(lastNameField)
                .isDisplayed();
    }


    public boolean isLastNameEnabled() {

        return waitUtils
                .waitForVisibility(lastNameField)
                .isEnabled();
    }


    public void enterLastName(String lastName) {

        WebElement field =
                waitUtils.waitForVisibility(lastNameField);

        field.clear();

        field.sendKeys(lastName);
    }


    public String getLastName() {

        return waitUtils
                .waitForVisibility(lastNameField)
                .getAttribute("value");
    }


    public void clearLastName() {

        waitUtils
                .waitForVisibility(lastNameField)
                .clear();
    }


    //=================================================
    // Zip Code
    //=================================================

    public boolean isZipCodeDisplayed() {

        return waitUtils
                .waitForVisibility(zipCodeField)
                .isDisplayed();
    }


    public boolean isZipCodeEnabled() {

        return waitUtils
                .waitForVisibility(zipCodeField)
                .isEnabled();
    }


    public String getZipCode() {

        return waitUtils
                .waitForVisibility(zipCodeField)
                .getAttribute("value");
    }


    public void enterZipCode(String zipCode) {

        WebElement field =
                waitUtils.waitForVisibility(zipCodeField);

        field.clear();

        field.sendKeys(zipCode);

        // Move focus away from the field
        field.sendKeys(Keys.TAB);
    }


    public void clearZipCode() {

        waitUtils
                .waitForVisibility(zipCodeField)
                .clear();
    }


    //=================================================
    // Buttons
    //=================================================

    public boolean isContinueButtonDisplayed() {

        return waitUtils
                .waitForVisibility(continueButton)
                .isDisplayed();
    }


    public boolean isContinueButtonEnabled() {

        return waitUtils
                .waitForVisibility(continueButton)
                .isEnabled();
    }


    public boolean isCancelButtonDisplayed() {

        return waitUtils
                .waitForVisibility(cancelButton)
                .isDisplayed();
    }
    
	
	  public void clickContinue() {
	  
	  WebElement button = waitUtils.waitForClickable(continueButton);
	  
	  browserUtils.clickUsingActions(button); }
	 
    
    public void clickContinueOverview() {

        WebElement button =
                waitUtils.waitForClickable(continueButton);

        browserUtils.scrollToElement(button);

        browserUtils.clickElement(button);
    }

    public void clickCancel() {

        WebElement button =
                waitUtils.waitForClickable(cancelButton);

        browserUtils.clickUsingActions(button);
    }
    
  //=================================================
 // Keyboard Navigation
 //=================================================

 public void focusFirstNameField() {

     waitUtils
             .waitForVisibility(firstNameField)
             .click();
 }


 public void focusLastNameField() {

     waitUtils
             .waitForVisibility(lastNameField)
             .sendKeys(Keys.TAB);
 }


 public void focusZipCodeField() {

     waitUtils
             .waitForVisibility(zipCodeField)
             .sendKeys(Keys.TAB);
 }


 public void focusContinueButton() {

     waitUtils
             .waitForVisibility(continueButton)
             .sendKeys(Keys.TAB);
 }


 //=================================================
 // Continue Using Enter
 //=================================================

 public void clickContinueUsingEnter() {

     WebElement button =
             waitUtils.waitForClickable(continueButton);

     button.sendKeys(Keys.ENTER);
 }


    //=================================================
    // Complete Checkout Information
    //=================================================

    public void enterCheckoutInformation(
            String firstName,
            String lastName,
            String zipCode) {

        enterFirstName(firstName);

        enterLastName(lastName);

        enterZipCode(zipCode);
    }


    public void completeCheckoutInformation(
            String firstName,
            String lastName,
            String zipCode) {

        enterCheckoutInformation(
                firstName,
                lastName,
                zipCode);

        clickContinue();
    }
}
