package com.qabrains.page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class LoginPage {
	
	private WebDriver driver;
	private WaitUtils waitUtils;
	private BrowserUtils browserUtils;


    public LoginPage(WebDriver driver) {

        this.driver = driver;
        waitUtils = new WaitUtils(driver);
        this.browserUtils = new BrowserUtils(driver);

    }
    

    //=================================================
    // Login Page Locators
    //=================================================
    
    By email = By.id("email");

    By password = By.id("password");

    By login = 
    		By.xpath("//button[contains(text(),'Login')]");
    
    By profile = 
    		By.xpath("//button[@aria-haspopup='menu' and @data-slot='dropdown-menu-trigger']");
    
    By logout = 
    		By.xpath("//button[@aria-haspopup='dialog' and @data-slot='dialog-trigger']");
    
    By confirmLogout = 
    		By.xpath("//button[@data-slot='dialog-close' and text()='Logout']");
    
    By emailValidation =
            By.xpath("//p[contains(normalize-space(),'Email is a required field')]");

    By passwordValidation =
            By.xpath("//p[contains(normalize-space(),'Password is a required field')]");

    By invalidEmailError =
            By.xpath("//*[contains(text(),'Password matched')]");

    By invalidPasswordError =
            By.xpath("//*[contains(text(),'Username matched')]");
    
    By invalidCredentialsError =
            By.xpath("//*[contains(text(),'Neither email nor password matched')]");

    By eyeIcon =
            By.xpath("//button[contains(@type,'button')]");
    
  
    //=================================================
    // Login Functionality
    //=================================================
    
    public void login(String user, String pass) {
    	
    	waitUtils.waitForVisibility(email);

    	driver.findElement(email).clear();
        if (user != null && !user.trim().isEmpty()) {
            driver.findElement(email).sendKeys(user.trim());
        }

        driver.findElement(password).clear();
        if (pass != null && !pass.trim().isEmpty()) {
            driver.findElement(password).sendKeys(pass.trim());
        }

        WebElement loginButton = waitUtils.waitForClickable(login);
        
        try {
            browserUtils.clickUsingActions(loginButton);
        } catch (Exception e) {
            System.out.println("Actions click failed. Trying normal click...");
            loginButton.click();
        }
        }
    
    public void waitForSuccessfulLogin() {

    	 waitUtils.waitForURLNotContains("login");
    }
    
    //=================================================
    // Logout
    //=================================================
    
    public void logout() {

    	waitUtils.waitForClickable(profile).click();

        waitUtils.waitForClickable(logout).click();

        waitUtils.waitForClickable(confirmLogout).click();
    }
    
    
    //=================================================
    // Login Button
    //=================================================

    public void clickLogin() {

        browserUtils.clickElement(
                waitUtils.waitForClickable(login));
    }
    
    
    //=================================================
    // Email Field Methods
    //=================================================
    
    public boolean isEmailDisplayed() {
        return driver.findElement(email).isDisplayed();
    }

    public boolean isEmailEnabled() {
        return driver.findElement(email).isEnabled();
    }

    public void enterEmail(String user) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(user);
    }

    public void clearEmail() {
        driver.findElement(email).clear();
    }

    public String getEmailValue() {
        return driver.findElement(email).getAttribute("value");
    }

    public boolean isEmailEmpty() {
        return getEmailValue().isEmpty();
    }
    
    //=================================================
    // Password Field Methods
    //=================================================
    
    public boolean isPasswordDisplayed() {
        return driver.findElement(password).isDisplayed();
    }

    public boolean isPasswordEnabled() {
        return driver.findElement(password).isEnabled();
    }

    public void enterPassword(String pass) {
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }

    public void clearPassword() {
        driver.findElement(password).clear();
    }

    public String getPasswordValue() {
        return driver.findElement(password).getAttribute("value");
    }

    public boolean isPasswordEmpty() {
        return getPasswordValue().isEmpty();
    }

    //=================================================
    // Login Button Methods
    //=================================================
    
    public boolean isLoginButtonDisplayed() {
        return driver.findElement(login).isDisplayed();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(login).isEnabled();
    }
    
    
    
    //=================================================
    // Password Mask & Eye Icon
    //=================================================
    
    public boolean isPasswordMasked() {
        return driver.findElement(password)
                .getAttribute("type")
                .equals("password");
    }

    public void clickEyeIcon() {
        driver.findElement(eyeIcon).click();
    }

    public boolean isPasswordVisible() {
        return driver.findElement(password)
                .getAttribute("type")
                .equals("text");
    }

    
    //=================================================
    // Keyboard Login
    //=================================================
    
    
    public void loginUsingEnterKey(String user, String pass) {

        enterEmail(user);
        enterPassword(pass);

        driver.findElement(password).sendKeys(Keys.ENTER);
    }
    
    //=================================================
    // Helper Methods
    //=================================================
    
    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getEmailPlaceholder() {
        return driver.findElement(email)
                .getAttribute("placeholder");
    }

    public String getPasswordPlaceholder() {
        return driver.findElement(password)
                .getAttribute("placeholder");
    }

    public void clearLoginForm() {

        clearEmail();
        clearPassword();
    }

    //=================================================
    // Validation Message Methods
    //=================================================
    
    
    public String getEmailValidationMessage() {

        waitUtils.waitForVisibility(emailValidation);

        return driver.findElement(emailValidation).getText();
    }

    public String getPasswordValidationMessage() {

        waitUtils.waitForVisibility(passwordValidation);

        return driver.findElement(passwordValidation).getText();
    }
    
    
    //=================================================
    // Invalid Login Message Methods
    //=================================================
    
    public String getInvalidEmailMessage() {

        waitUtils.waitForVisibility(invalidEmailError);

        return driver.findElement(invalidEmailError).getText();
    }

    public String getInvalidPasswordMessage() {

        waitUtils.waitForVisibility(invalidPasswordError);

        return driver.findElement(invalidPasswordError).getText();
    }

    public String getInvalidCredentialsMessage() {

        waitUtils.waitForVisibility(invalidCredentialsError);

        return driver.findElement(invalidCredentialsError).getText();
    }
    
    
    //=================================================
    // Utility Methods
    //=================================================
    
    public boolean isLoginPageDisplayed() {

        try {

            return waitUtils
                    .waitForVisibility(email)
                    .isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
    
    public boolean isLoggedIn() {

        return !driver.getCurrentUrl().contains("login");
    }
    
    //=================================================
    // Failed Test Cases
    //=================================================
    
    public String getErrorMessage() {

        waitUtils.waitForVisibility(invalidEmailError);

        return driver.findElement(invalidEmailError).getText();
    }
    
    //=================================================
    // Data Driven Helper Method
    //=================================================

    public String getLoginResult() {

        // Login Successful
        if (isLoggedIn()) {
            return "Login successful";
        }

        // Small wait for validation messages
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Both Email & Password Empty
        if (driver.findElements(emailValidation).size() > 0
                && driver.findElement(emailValidation).isDisplayed()
                && driver.findElements(passwordValidation).size() > 0
                && driver.findElement(passwordValidation).isDisplayed()) {

            return getEmailValidationMessage() + "\n"
                    + getPasswordValidationMessage();
        }

        // Empty Email
        if (driver.findElements(emailValidation).size() > 0
                && driver.findElement(emailValidation).isDisplayed()) {

            return getEmailValidationMessage();
        }

        // Empty Password
        if (driver.findElements(passwordValidation).size() > 0
                && driver.findElement(passwordValidation).isDisplayed()) {

            return getPasswordValidationMessage();
        }

        // Invalid Email
        if (driver.findElements(invalidEmailError).size() > 0
                && driver.findElement(invalidEmailError).isDisplayed()) {

            return getInvalidEmailMessage();
        }

        // Invalid Password
        if (driver.findElements(invalidPasswordError).size() > 0
                && driver.findElement(invalidPasswordError).isDisplayed()) {

            return getInvalidPasswordMessage();
        }

        // Invalid Credentials
        if (driver.findElements(invalidCredentialsError).size() > 0
                && driver.findElement(invalidCredentialsError).isDisplayed()) {

            return getInvalidCredentialsMessage();
        }

        return "Unknown Result";
    }
    
    public void waitForLoginResult() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(driver -> {

            // Login successful
            if (!driver.getCurrentUrl().contains("login")) {
                return true;
            }

            // Email validation
            if (!driver.findElements(emailValidation).isEmpty()
                    && driver.findElement(emailValidation).isDisplayed()) {
                return true;
            }

            // Password validation
            if (!driver.findElements(passwordValidation).isEmpty()
                    && driver.findElement(passwordValidation).isDisplayed()) {
                return true;
            }

            // Invalid email
            if (!driver.findElements(invalidEmailError).isEmpty()
                    && driver.findElement(invalidEmailError).isDisplayed()) {
                return true;
            }

            // Invalid password
            if (!driver.findElements(invalidPasswordError).isEmpty()
                    && driver.findElement(invalidPasswordError).isDisplayed()) {
                return true;
            }

            // Invalid credentials
            if (!driver.findElements(invalidCredentialsError).isEmpty()
                    && driver.findElement(invalidCredentialsError).isDisplayed()) {
                return true;
            }

            return false;
        });
    }
    
}

    
    
    
    
    
    
    
    

