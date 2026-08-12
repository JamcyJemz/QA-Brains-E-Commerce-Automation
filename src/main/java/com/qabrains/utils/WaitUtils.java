package com.qabrains.utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	private final WebDriver driver;

    public WaitUtils(WebDriver driver) {
    	
        this.driver = driver;

    }
    
    private WebDriverWait getWait(int seconds) {

        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public WebElement waitForVisibility(By locator) {

        return getWait(20)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    public WebElement waitForVisibility(WebElement element) {

        return getWait(20)
                .until(ExpectedConditions.visibilityOf(element));
    }
    
    public WebElement waitForClickable(By locator) {

        WebDriverWait wait = getWait(20);

        wait.ignoring(StaleElementReferenceException.class);

        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    public void waitForURLContains(String text) {

        getWait(15)
                .until(ExpectedConditions.urlContains(text));
    }

    public void waitForURLNotContains(String text) {

        getWait(15)
                .until(ExpectedConditions.not(
                        ExpectedConditions.urlContains(text)));
    }

    public void waitForInvisibility(By locator) {

        getWait(20)
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    
    public WebElement waitForClickable(WebElement element) {

        return getWait(20)
                .until(ExpectedConditions.elementToBeClickable(element));
    }
    
    public WebElement waitForPresence(By locator) {

        return getWait(20)
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean waitForTextPresent(By locator, String text) {

        return getWait(20)
                .until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public void waitForPageTitleContains(String title) {

        getWait(20)
                .until(ExpectedConditions.titleContains(title));
    }
    
    public List<WebElement> waitForAllVisible(By locator) {

        return getWait(20)
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));

    }
    
    public void waitForSeconds(int seconds) {

        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public void clickElement(By locator) {

        WebDriverWait wait = getWait(20);

        wait.ignoring(StaleElementReferenceException.class);

        wait.until(driver -> {

            try {

                WebElement element = driver.findElement(locator);

                if (element.isDisplayed() && element.isEnabled()) {
                    element.click();
                    return true;
                }

                return false;

            } catch (StaleElementReferenceException e) {

                return false;
            }
        });
    }
    

}
