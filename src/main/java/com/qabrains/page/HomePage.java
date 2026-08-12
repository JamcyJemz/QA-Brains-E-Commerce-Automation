package com.qabrains.page;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qabrains.utils.BrowserUtils;
import com.qabrains.utils.WaitUtils;

public class HomePage {
	
	private WebDriver driver;
	private WaitUtils waitUtils;
	private BrowserUtils browserUtils;
	
    public HomePage(WebDriver driver) {
    	
        this.driver = driver;
        waitUtils = new WaitUtils(driver);
        this.browserUtils = new BrowserUtils(driver);
    }
    
    //=================================================
    // Logo Locators
    //=================================================
    
    private By logo = By.xpath("//img[@alt='logo']");

    private By logoLink = By.xpath("//a[@href='/ecommerce']");

    //=================================================
    // Product & Sorting Locators
    //=================================================

    private By sortingOptions = 
    		By.xpath("//div[@role='option']");
    
    private By sortingSearch = 
    		By.cssSelector("input[placeholder='Search...']");
    
    private By noFrameworkMessage =
            By.cssSelector("div[cmdk-empty]");

    private By productCards =
            By.cssSelector("div.flex.flex-col.gap-3.relative.group");

    private By productNames =
            By.xpath("//a[contains(@class,'font-semibold') and contains(@href,'product-details')]");

    private By productPrices =
            By.xpath("//span[contains(@class,'font-bold') and (contains(text(),'$') or contains(text(),'₹'))]");

    private By orderBy =
            By.xpath("//button[@role='combobox']");
    
    private By productLink = 
    		By.xpath(".//a[contains(@href,'/product-details?id=')]");
        
    private By firstProduct = 
    		By.xpath("(//a[contains(@href,'/product-details?id=')])[1]");
    
    private By productsTitle = 
    		By.xpath("//h3[normalize-space()='Products']");
    
    //=================================================
    // Logo Methods
    //=================================================
    
    public boolean isLogoDisplayed() {

        return waitUtils.waitForVisibility(logo).isDisplayed();
    }

    public void clickLogo() {

        WebElement logo = waitUtils.waitForClickable(logoLink);

        browserUtils.clickElement(logo);

    }
    
    //=================================================
    // Order By Methods
    //=================================================

    public boolean isOrderByDisplayed() {

        return waitUtils.waitForVisibility(orderBy).isDisplayed();
    }

    public void clickOrderBy() {

        waitUtils.waitForClickable(orderBy).click();
    }

    public String getOrderByText() {

        return waitUtils.waitForVisibility(orderBy)
                .getText()
                .trim();
    }
    
    //=================================================
    // Product Methods
    //=================================================
    
    public List<WebElement> getProductCards() {

        waitUtils.waitForVisibility(productCards);

        return driver.findElements(productCards);
    }

    public List<String> getProductNames() {

        waitUtils.waitForVisibility(productNames);

        List<String> names = new ArrayList<>();

        for (WebElement element : driver.findElements(productNames)) {

            names.add(element.getText().trim());
        }

        return names;
    }

    public List<String> getProductPrices() {

        waitUtils.waitForVisibility(productPrices);

        List<String> prices = new ArrayList<>();

        for (WebElement element : driver.findElements(productPrices)) {

            prices.add(element.getText().trim());
        }

        return prices;
    }
    
    public List<WebElement> getAllProducts() {

        return waitUtils.waitForAllVisible(productCards);

    }
    
    public void clickFirstProduct() {

        waitUtils.waitForClickable(firstProduct).click();

    }
    
    public void clickProduct(int index) {

        List<WebElement> cards =
                waitUtils.waitForAllVisible(productCards);

        WebElement card = cards.get(index);

        WebElement link = card.findElement(productLink);

        waitUtils.waitForClickable(link);

        browserUtils.clickUsingActions(link);
    }
    
    public boolean isProductsPageDisplayed() {

        return waitUtils.waitForVisibility(productsTitle).isDisplayed();

    }
    
    public void waitForProductsPage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/ecommerce"));
    }
    
    //=================================================
    // Sorting Methods
    //=================================================
  
    public List<String> getSortingOptions() {

        List<String> options = new ArrayList<>();

        // Check normal sorting options
        List<WebElement> elements =
                driver.findElements(sortingOptions);

        for (WebElement element : elements) {

            String text = element.getText().trim();

            if (!text.isEmpty()) {
                options.add(text);
            }
        }

        // Check "No framework found" message
        List<WebElement> noResult =
                driver.findElements(noFrameworkMessage);

        if (!noResult.isEmpty()) {

            String text = noResult.get(0).getText().trim();

            if (!text.isEmpty()) {
                options.add(text);
            }
        }

        return options;
    }

    public void selectSortingOption(String option) {

        clickOrderBy();

        List<WebElement> options =
                driver.findElements(sortingOptions);

        for (WebElement element : options) {

            if (element.getText().trim()
                    .equalsIgnoreCase(option)) {

                element.click();
                break;
            }
        }
    }
    
    public void searchSortingOption(String text) {

        WebElement searchBox = waitUtils.waitForVisibility(sortingSearch);

        searchBox.clear();
        searchBox.sendKeys(text);
    }
    
    public List<String> getFilteredSortingOptions() {

        waitUtils.waitForVisibility(sortingOptions);

        List<String> options = new ArrayList<>();

        for (WebElement element : driver.findElements(sortingOptions)) {

            options.add(element.getText().trim());
        }

        return options;
    }
    
    //=================================================
    // Wishlist Locators
    //=================================================
    
    private By wishlistIcons =
            By.xpath("//span[@role='button']/button");

    private By profileMenu =
            By.xpath("//button[@data-slot='dropdown-menu-trigger']");

    private By wishlistHeader =
            By.xpath("//div[@role='menuitem' and normalize-space()='Favorites']");

    private By removeWishlist =
            By.xpath("//button[@type='button' and contains(@style,'rgb(255, 0, 0)')]");

    private By successToast =
            By.xpath("//div[contains(@class,'toast')]");

    private By getSuccess =
            By.xpath("//li[@data-type='success']//div[@data-title]");

    private By getRemoveSuccess =
            By.xpath("//li[@data-type='warning']//div[@data-title]");
    
    //=================================================
    // Wishlist Methods
    //=================================================
    
    public List<WebElement> getWishlistIcons() {

        waitUtils.waitForVisibility(wishlistIcons);

        return driver.findElements(wishlistIcons);
    }

    public void clickWishlistIcon() {

        waitUtils.waitForClickable(wishlistIcons).click();
    }

    public void clickWishlistIcon(int index) {

        List<WebElement> icons = getWishlistIcons();

        WebElement icon = icons.get(index);
    
        browserUtils.clickElement(icon);
   
    }
    
    public void openProfileMenu() {

        waitUtils.waitForClickable(profileMenu).click();
    }

    public void waitForProfileMenuToBeClickable() {

        waitUtils.waitForClickable(profileMenu);
    }

    public void openWishlist() {

        waitUtils.waitForClickable(wishlistHeader).click();
    }

    public boolean isProductAddedToWishlist() {

        return waitUtils.waitForVisibility(removeWishlist).isDisplayed();
    }

    public boolean isWishlistIconRed(int index) {

        List<WebElement> icons = driver.findElements(wishlistIcons);

        String style = icons.get(index).getAttribute("style");

        return style.contains("rgb(255, 0, 0)");
    }

    public List<WebElement> getRemoveWishlistButtons() {

        waitUtils.waitForVisibility(removeWishlist);

        return driver.findElements(removeWishlist);
    }

    public void removeFirstWishlistProduct() {

        for (int i = 0; i < 3; i++) {

            try {

                WebElement button = waitUtils.waitForClickable(removeWishlist);

                browserUtils.clickElement(button);

                return;

            } catch (StaleElementReferenceException e) {
            	
            }
        }

        throw new RuntimeException("Unable to remove wishlist product.");
    }

    public boolean isWishlistEmpty() {

        return driver.findElements(removeWishlist).isEmpty();
    }

    public void removeProductFromWishlist() {

    	for (int i = 0; i < 3; i++) {

            try {

                WebElement button = waitUtils.waitForClickable(removeWishlist);
                browserUtils.clickElement(button);
                return;

            } catch (StaleElementReferenceException e) {

                // Retry by locating the element again
            }
        }

        throw new RuntimeException("Unable to click Remove button after retries.");
    }

    public boolean isProductRemovedFromWishlist() {

        return driver.findElements(removeWishlist).isEmpty();
    }

    public String getSuccessMessage() {

        return waitUtils.waitForVisibility(getSuccess)
                .getText()
                .trim();
    }

    public String getRemoveMessage() {

        return waitUtils.waitForVisibility(getRemoveSuccess)
                .getText()
                .trim();
    }
    
    public int getWishlistCount() {

        return driver.findElements(removeWishlist).size();
    }
    
    public void waitForWishlistPageToLoad() {

        waitUtils.waitForVisibility(removeWishlist);
    }
    
    
    //=================================================
    // Utility Methods
    //=================================================
    
    public void waitForSeconds(int seconds) {

        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    //=================================================
    // Toast Message
    //=================================================
    
    public void waitForSuccessToastToDisappear() {

        waitUtils.waitForInvisibility(successToast);
    }
    
  //=================================================
    // Add to cart Locator
    //=================================================
    
    private By addToCartButtons = 
    		By.xpath("//button[normalize-space()='Add to cart' or normalize-space()='Remove from cart']");
 
  
    //=================================================
    // Add To cart
    //=================================================
    
    public List<WebElement> getAddToCartButtons() {

        waitUtils.waitForVisibility(addToCartButtons);

        return driver.findElements(addToCartButtons);
    }
    
    public boolean areAllAddToCartButtonsClickable() {

    	List<WebElement> buttons = getAddToCartButtons();

        if (buttons.size() != 9) {
            return false;
        }

        for (WebElement button : buttons) {

            button = waitUtils.waitForClickable(button);

            if (!button.isDisplayed() || !button.isEnabled()) {
                return false;
            }
        }

        return true;  
  }
    
    public List<WebElement> getCartButtons() {

    	waitUtils.waitForVisibility(addToCartButtons);

        List<WebElement> buttons = driver.findElements(addToCartButtons);

        return buttons;
    }
    
    public void clickAddToCartButton(int index) {

    	List<WebElement> buttons = getCartButtons();

        WebElement button = waitUtils.waitForClickable(buttons.get(index));

        browserUtils.clickElement(button);
    }

    public boolean isProductAddedToCart(int index) {

        List<WebElement> buttons = getCartButtons();

        return buttons.get(index)
                      .getText()
                      .trim()
                      .equalsIgnoreCase("Remove from cart");
    }
    
    //=================================================
    // Remove from cart
    //=================================================
    
    public void clickRemoveFromCartButton(int index) {

        List<WebElement> buttons = getCartButtons();

        WebElement button = waitUtils.waitForClickable(buttons.get(index));

        browserUtils.clickElement(button);
    }
    
    public boolean isProductRemovedFromCart(int index) {

        List<WebElement> buttons = getCartButtons();

        return buttons.get(index)
                      .getText()
                      .trim()
                      .equalsIgnoreCase("Add to cart");
    }
}
