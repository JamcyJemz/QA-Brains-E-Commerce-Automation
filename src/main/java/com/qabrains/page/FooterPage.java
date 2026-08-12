package com.qabrains.page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qabrains.utils.WaitUtils;

public class FooterPage {
	
	private final WebDriver driver;
    private final WaitUtils waitUtils;

    public FooterPage(WebDriver driver) {

        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    //=================================================
    // Locators
    //=================================================
    
    private final By footer =
            By.id("footer");

    private final By companyLogoLink =
            By.xpath("//footer//a[img[@alt='logo']]");

    private final By companyInfo =
            By.xpath("//*[contains(text(),'Company')]");

    private final By qaTopicsLinks =
            By.xpath("//h3[text()='QA Topics']/following-sibling::ul/li/a");

    private final By quickLinks =
            By.xpath("//h3[text()='Quick Links']/following-sibling::ul/li/a");

    private final By socialMediaLinks =
            By.xpath("//footer//a[contains(@href,'linkedin') or contains(@href,'facebook') or contains(@href,'youtube')]");

    private final By supportEmail =
            By.xpath("//a[contains(@href,'mailto:')]");

    private final By copyrightText =
            By.xpath("//*[contains(text(),'Copyright') or contains(text(),'©')]");
    
    //=================================================
    // Reusable Methods
    //=================================================
    
    private WebElement getElement(By locator) {

        return waitUtils.waitForVisibility(locator);
    }
    
    //=================================================
    // Visibility Methods
    //=================================================
    
    public boolean isFooterDisplayed() {

        return getElement(footer).isDisplayed();
    }

    public boolean isCompanyInfoDisplayed() {

        return getElement(companyInfo).isDisplayed();
    }

    public boolean isCopyrightDisplayed() {

        return getElement(copyrightText).isDisplayed();
    }
    
    //=================================================
    // Getter Methods
    //=================================================
    
    public WebElement getFooter() {

        return getElement(footer);
    }

    public WebElement getCompanyLogoLink() {

        return getElement(companyLogoLink);
    }

    public WebElement getSupportEmailLink() {

        return getElement(supportEmail);
    }

    public List<WebElement> getQATopicLinks() {

        waitUtils.waitForVisibility(qaTopicsLinks);

        return driver.findElements(qaTopicsLinks);
    }

    public List<WebElement> getQuickLinks() {

        waitUtils.waitForVisibility(quickLinks);

        return driver.findElements(quickLinks);
    }

    public List<WebElement> getSocialMediaLinks() {

        waitUtils.waitForVisibility(socialMediaLinks);

        return driver.findElements(socialMediaLinks);
    }
   
    
}

