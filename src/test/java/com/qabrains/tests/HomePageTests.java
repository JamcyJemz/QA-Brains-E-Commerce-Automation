package com.qabrains.tests;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.dataprovider.HomePageDataProvider;
import com.qabrains.page.HomePage;
import com.qabrains.utils.ExcelUtils;
import com.qabrains.utils.WaitUtils;

public class HomePageTests extends BaseClass {
	
	 HomePage homePage;
	 WaitUtils wait;
	 private ExcelUtils excel;
	 
	 @BeforeMethod
	    public void initialize() throws Exception{

	        homePage = new HomePage(driver);
	        excel = new ExcelUtils(
	                "src/test/resources/TestData.xlsx",
	                "SortingSearchData");
	    }
	
	 @Test(priority = 1)
	    public void verifyLogoDisplayed() {
		 
		 loginToApplication();
		 
		 Assert.assertTrue(homePage.isLogoDisplayed(),
	                "Homepage logo is not displayed.");
	    }
	 
	 @Test(priority = 2)
	 public void verifyLogoClick() {
	     
		    loginToApplication();

		    HomePage homePage = new HomePage(driver);
		    
		     homePage.clickLogo();
		    
		    Assert.assertTrue(driver.getCurrentUrl().contains("ecommerce"),
		            "Logo click did not navigate to the Homepage.");     
	 }
	 
	 @Test(priority = 3)
	    public void verifyProductCardsDisplayed() {
		 
		 loginToApplication();

		    homePage = new HomePage(driver);

		    Assert.assertEquals(homePage.getProductCards().size(), 9,
		            "Incorrect number of product cards displayed.");
	    }

	    @Test(priority = 4)
	    public void verifyProductNamesDisplayed() {

	    	loginToApplication();

	        homePage = new HomePage(driver);

	        List<String> productNames = homePage.getProductNames();

	        Assert.assertFalse(productNames.isEmpty(),
	                "Product names are not displayed.");

	        for (String productName : productNames) {
	            Assert.assertFalse(productName.isBlank(),
	                    "One or more product names are missing.");
	        }
	    }

	    @Test(priority = 5)
	    public void verifyProductPricesDisplayed() {

	    	loginToApplication();

	        homePage = new HomePage(driver);

	        List<String> prices = homePage.getProductPrices();

	        Assert.assertFalse(prices.isEmpty(),
	                "Product prices are not displayed.");

	        for (String price : prices) {
	        
	            Assert.assertFalse(price.isBlank(),
	                    "One or more product prices are missing.");
	        }
	    }
	    
	    @Test(priority = 6)
	    public void verifyAllAddToCartButtonsDisplayed() {
	    	
	    	loginToApplication();

	        List<WebElement> buttons = homePage.getAddToCartButtons();

	        Assert.assertEquals(buttons.size(), 9,
	                "Incorrect number of Add to Cart buttons.");

	        for (WebElement button : buttons) {
	            Assert.assertTrue(button.isDisplayed(),
	                    "One or more Add to Cart buttons are not displayed.");
	    }
	    }
	    
	    @Test(priority = 7)
	    public void verifyAllAddToCartButtonsClickable() {
	    	
	    	loginToApplication();

	        Assert.assertTrue(
	                homePage.areAllAddToCartButtonsClickable(),
	                "All Add to Cart buttons should be clickable.");
	    }
	    
	 @Test(priority = 8)
	 public void verifyProductAddedToCart() {

		 loginToApplication();

		    for (int i = 0; i < 9; i++) {

		        homePage.clickAddToCartButton(i);

		        Assert.assertTrue(
		                homePage.isProductAddedToCart(i),
		                "Product " + (i + 1) + " was not added to the cart.");
		    }
	 }
	 
	 @Test(priority = 9)
	 public void verifyProductRemovedFromCart() {

	     loginToApplication();

	     // Add all products first
	     for (int i = 0; i < 9; i++) {
	         homePage.clickAddToCartButton(i);
	     }

	     // Remove all products
	     for (int i = 0; i < 9; i++) {

	         homePage.clickRemoveFromCartButton(i);

	         Assert.assertTrue(
	                 homePage.isProductRemovedFromCart(i),
	                 "Product " + (i + 1) + " was not removed from the cart.");
	     }
	 }
	    

	    @Test(priority = 10)
	    public void verifyOrderByDropdownDisplayed() {

	    	loginToApplication();

	        homePage = new HomePage(driver);

	        Assert.assertTrue(homePage.isOrderByDisplayed(),
	                "Order By dropdown is not displayed.");
	    }
	    
	    @Test(priority = 11)
	    public void verifyDefaultOrderByValue() {

	        loginToApplication();

	        homePage = new HomePage(driver);

	        String actualValue = homePage.getOrderByText();

	        Assert.assertEquals(actualValue,
	                "Select...",
	                "Incorrect default dropdown value.");
	    }
	    
	    @Test(priority = 12)
	    public void verifyOrderByDropdownOpens() {

	        loginToApplication();

	        homePage = new HomePage(driver);

	        homePage.clickOrderBy();

	        Assert.assertFalse(homePage.getSortingOptions().isEmpty(),
	                "Sorting options are not displayed.");
	    	
	    	
	    }
	    
	    @Test(priority = 13)
	    public void verifySortingOptionsDisplayed() {

	        loginToApplication();

	        homePage = new HomePage(driver);
	        
	        homePage.clickOrderBy();

	        List<String> options = homePage.getSortingOptions();
	        
	        

	        Assert.assertTrue(options.contains("A to Z (Ascending)"),
	                "A to Z (Ascending) option is not displayed.");

	        Assert.assertTrue(options.contains("Z to A (Descending)"),
	                "Z to A (Descending) option is not displayed.");

	        Assert.assertTrue(options.contains("Low to High (Price)"),
	                "Low to High (Price) option is not displayed.");

	        Assert.assertTrue(options.contains("High to Low (Price)"),
	                "High to Low (Price) option is not displayed.");
	    }
	  	   
	 
	 @Test(
		        priority = 14,
		        dataProvider = "sortingSearchData",
		        dataProviderClass = HomePageDataProvider.class
		)
		public void verifySortingDropdownSearch(
		        int row,
		        String searchText,
		        String expectedResult) throws Exception {

		    // Login to application
		    loginToApplication();

		    // Open the Order By dropdown
		    homePage.clickOrderBy();

		    // Search for the specified sorting option
		    homePage.searchSortingOption(searchText);

		    // Capture actual sorting options displayed
		    List<String> actualOptions =
		            homePage.getSortingOptions();

		    String actualResult =
		            String.join("\n", actualOptions);

		    // Normalize expected result
		    String expected = expectedResult
		            .trim()
		            .replace("\r", "")
		            .replace("\n", " ")
		            .replaceAll("\\s+", " ");

		    // Normalize actual result
		    String actual = actualResult
		            .trim()
		            .replace("\r", "")
		            .replace("\n", " ")
		            .replaceAll("\\s+", " ");

		    // Determine test status
		    String status = expected.equalsIgnoreCase(actual)
		            ? "Pass"
		            : "Fail";

		    // Write actual result to Excel
		    excel.writeData(row, 3, actualResult);

		    // Write test status to Excel
		    excel.writeData(row, 4, status);

		    // Save updated Excel workbook
		    excel.saveWorkbook();

		    // Validate expected result against actual result
		    Assert.assertEquals(
		            actual,
		            expected,
		            "Sorting dropdown search validation failed for: "
		                    + searchText
		    );
		} 
	 

}
