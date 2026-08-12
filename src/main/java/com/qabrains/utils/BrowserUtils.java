package com.qabrains.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class BrowserUtils {
	
	private final WebDriver driver;

    public BrowserUtils(WebDriver driver) {
        this.driver = driver;
    }
    
    private JavascriptExecutor getJsExecutor() {
        return (JavascriptExecutor) driver;
    }
    
    public void scrollToElement(WebElement element) {

        getJsExecutor().executeScript(
                "arguments[0].scrollIntoView(true);",
                element
        );
    }


    public void scrollToBottom() {

        getJsExecutor().executeScript(
                "window.scrollTo(0, document.body.scrollHeight);"
        );
    }
    
    public void scrollToTop() {

        getJsExecutor().executeScript(
                "window.scrollTo(0,0);"
        );
    }
    
    public void clickElement(WebElement element) {

        getJsExecutor().executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );

        getJsExecutor().executeScript(
                "arguments[0].click();",
                element
        );
    }
    
    public void switchToNewTab(String parentWindow) {

        for (String window : driver.getWindowHandles()) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);
                break;
            }
        }
    }
    
    public void clickUsingActions(WebElement element) {

        getJsExecutor().executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element);

        new Actions(driver)
                .moveToElement(element)
                .click()
                .perform();
    }
    
    public void refreshPage() {

        driver.navigate().refresh();
    }
    
    public void back() {

        driver.navigate().back();
    }
    
    public void forward() {

        driver.navigate().forward();
    }


}
