package com.qabrains.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.dataprovider.CheckoutDataProvider;
import com.qabrains.page.CartPage;
import com.qabrains.page.CheckoutInformationPage;
import com.qabrains.page.HeaderPage;
import com.qabrains.page.HomePage;
import com.qabrains.page.LoginPage;
import com.qabrains.page.ProductDetailsPage;
import com.qabrains.utils.ExcelUtils;

public class CheckoutTests extends BaseClass {

    private LoginPage loginPage;
    private HomePage homePage;
    private ProductDetailsPage productDetailsPage;
    private CartPage cartPage;
    private HeaderPage headerPage;
    private CheckoutInformationPage checkoutInformationPage;
    private ExcelUtils excel;


    //=================================================
    // Initialization
    //=================================================

    @BeforeMethod
    public void initialize() throws Exception {

        loginPage = new LoginPage(driver);

        homePage = new HomePage(driver);

        productDetailsPage = new ProductDetailsPage(driver);

        cartPage = new CartPage(driver);

        headerPage = new HeaderPage(driver);

        checkoutInformationPage =
                new CheckoutInformationPage(driver);

        excel = new ExcelUtils(
                "src/test/resources/TestData.xlsx",
                "CheckOut");
    }
    
    @AfterMethod
    public void closeExcel() throws Exception {

        if (excel != null) {
            excel.closeWorkbook();
        }
    }


    //=================================================
    // Navigation
    //=================================================

    private void navigateToCheckoutInformation(
            String email,
            String password) {

        // Login
        loginPage.login(email, password);

        loginPage.waitForSuccessfulLogin();

        // Products page
        homePage.waitForProductsPage();

        // Add one product
        homePage.clickProduct(0);

        productDetailsPage.waitForProductDetailsPage();

        productDetailsPage.clickAddToCart();

        productDetailsPage.waitForSuccessToastToDisappear();

        productDetailsPage.clickBackToProducts();

        homePage.waitForProductsPage();

        // Cart
        headerPage.clickCart();

        cartPage.waitForCartPage();

        // Checkout
        cartPage.clickCheckout();

        // Checkout Information
        checkoutInformationPage
                .waitForCheckoutInformationPage();
    }
    
    
    @Test(priority = 1)
    public void verifyCheckoutInformationPageDisplayed() {

        navigateToCheckoutInformation(
                config.getProperty("username"),
                config.getProperty("password")
        );

        Assert.assertTrue(
                checkoutInformationPage.isCheckoutInformationPageDisplayed(),
                "Checkout Information page is not displayed."
        );
    }
    
    @Test(priority = 2)
    public void verifyEmailFieldDisplayedAndDisabled() {

        navigateToCheckoutInformation(
                config.getProperty("username"),
                config.getProperty("password")
        );

        Assert.assertTrue(
                checkoutInformationPage.isEmailDisplayed(),
                "Email field is not displayed."
        );

        Assert.assertTrue(
                checkoutInformationPage.isEmailDisabled(),
                "Email field is not disabled."
        );
    }
    
    @Test(priority = 3)
    public void verifyFirstNameFieldDisplayedAndEnabled() {

        navigateToCheckoutInformation(
                config.getProperty("username"),
                config.getProperty("password")
        );

        Assert.assertTrue(
                checkoutInformationPage.isFirstNameDisplayed(),
                "First Name field is not displayed."
        );

        Assert.assertTrue(
                checkoutInformationPage.isFirstNameEnabled(),
                "First Name field is disabled."
        );
    }
    
    @Test(priority = 4)
    public void verifyLastNameFieldDisplayedAndEnabled() {

        navigateToCheckoutInformation(
                config.getProperty("username"),
                config.getProperty("password")
        );

        Assert.assertTrue(
                checkoutInformationPage.isLastNameDisplayed(),
                "Last Name field is not displayed."
        );

        Assert.assertTrue(
                checkoutInformationPage.isLastNameEnabled(),
                "Last Name field is disabled."
        );
    }
    
    @Test(priority = 5)
    public void verifyZipCodeFieldDisplayedAndEnabled() {

        navigateToCheckoutInformation(
                config.getProperty("username"),
                config.getProperty("password")
        );

        Assert.assertTrue(
                checkoutInformationPage.isZipCodeDisplayed(),
                "Zip Code field is not displayed."
        );

        Assert.assertTrue(
                checkoutInformationPage.isZipCodeEnabled(),
                "Zip Code field is disabled."
        );
    }
    
    @Test(priority = 6)
    public void verifyContinueButtonDisplayedAndEnabled() {

        navigateToCheckoutInformation(
                config.getProperty("username"),
                config.getProperty("password")
        );

        Assert.assertTrue(
                checkoutInformationPage.isContinueButtonDisplayed(),
                "Continue button is not displayed."
        );

        Assert.assertTrue(
                checkoutInformationPage.isContinueButtonEnabled(),
                "Continue button is disabled."
        );
    }
    
    @Test(priority = 7)
    public void verifyCancelButtonDisplayed() {

        navigateToCheckoutInformation(
                config.getProperty("username"),
                config.getProperty("password")
        );

        Assert.assertTrue(
                checkoutInformationPage.isCancelButtonDisplayed(),
                "Cancel button is not displayed."
        );
    }
    
    //=================================================
    // Normalize Result
    //=================================================

    private String normalizeResult(String result) {

        if (result == null) {
            return "";
        }

        return result
                .trim()
                .replace(".", "")
                .replace("\r", "")
                .replace("\n", " ")
                .replaceAll("\\s+", " ");
    }


    //=================================================
    // Write Result to Excel
    //=================================================

    private void writeResultToExcel(
            int row,
            String actualResult,
            String status) throws Exception {

        // Column H - Actual Result
        excel.writeData(
                row,
                7,
                actualResult
        );

        // Column I - Status
        excel.writeData(
                row,
                8,
                status
        );

        excel.saveWorkbook();
    }


    //=================================================
    // Data Driven Checkout Test
    //=================================================

    @Test(
            priority = 8,
            dataProvider = "checkoutData",
            dataProviderClass = CheckoutDataProvider.class
    )
    public void verifyCheckoutInformationUsingExcel(
            int row,
            String email,
            String password,
            String firstName,
            String lastName,
            String zipCode,
            String expectedResult,
            String testType) throws Exception {

        String actualResult = "";
        String status = "Fail";

        try {

            // Navigate to Checkout Information
            navigateToCheckoutInformation(
                    email,
                    password
            );

            // Enter Checkout Information
            checkoutInformationPage
                    .enterCheckoutInformation(
                            firstName,
                            lastName,
                            zipCode
                    );


            //=========================================
            // Rows 1, 2, 3
            // Valid partial information
            //=========================================

            if (row == 1
                    || row == 2
                    || row == 3) {

                boolean valuesAccepted = true;

                if (!firstName.isEmpty()) {

                    valuesAccepted =
                            valuesAccepted
                            && checkoutInformationPage
                            .getFirstName()
                            .equals(firstName);
                }

                if (!lastName.isEmpty()) {

                    valuesAccepted =
                            valuesAccepted
                            && checkoutInformationPage
                            .getLastName()
                            .equals(lastName);
                }

                if (!zipCode.isEmpty()) {

                    valuesAccepted =
                            valuesAccepted
                            && checkoutInformationPage
                            .getZipCode()
                            .equals(zipCode);
                }

                actualResult =
                        valuesAccepted
                        ? "Accepted"
                        : "Value not accepted";
            }


            //=========================================
            // Row 4
            // All valid information
            //=========================================

            else if (row == 4) {

                checkoutInformationPage.clickContinue();

                checkoutInformationPage
                        .waitForCheckoutOverviewPage();

                actualResult =
                        "Overview page opens";
            }


            //=========================================
            // Rows 5, 6, 7, 8
            // Mandatory field validation
            //=========================================

            else if (row == 5
                    || row == 6
                    || row == 7
                    || row == 8) {

                checkoutInformationPage.clickContinue();

                if (driver.getCurrentUrl()
                        .contains("checkout-overview")) {

                    actualResult =
                            "Overview page opens";

                } else {

                    actualResult =
                            "Validation displayed";
                }
            }


            //=========================================
            // Rows 9, 10, 11
            // Valid boundary / special values
            //=========================================

            else if (row == 9
                    || row == 10
                    || row == 11) {

                boolean valuesAccepted = true;

                if (!firstName.isEmpty()) {

                    valuesAccepted =
                            valuesAccepted
                            && checkoutInformationPage
                            .getFirstName()
                            .equals(firstName);
                }

                if (!lastName.isEmpty()) {

                    valuesAccepted =
                            valuesAccepted
                            && checkoutInformationPage
                            .getLastName()
                            .equals(lastName);
                }

                if (!zipCode.isEmpty()) {

                    valuesAccepted =
                            valuesAccepted
                            && checkoutInformationPage
                            .getZipCode()
                            .equals(zipCode);
                }

                actualResult =
                        valuesAccepted
                        ? "Accepted"
                        : "Value not accepted";
            }


            //=========================================
            // Rows 12, 13, 14, 15, 16
            // Invalid values
            //=========================================

            else if (row == 12
                    || row == 13
                    || row == 14
                    || row == 15
                    || row == 16) {

                checkoutInformationPage.clickContinue();

                if (driver.getCurrentUrl()
                        .contains("checkout-overview")) {

                    actualResult =
                            "Overview page opens";

                } else {

                    actualResult =
                            "Validation displayed";
                }
            }


            //=========================================
            // Row 17
            // Alphanumeric ZIP Code
            //=========================================

            else if (row == 17) {

                boolean valuesAccepted =
                        checkoutInformationPage
                        .getFirstName()
                        .equals(firstName)
                        &&
                        checkoutInformationPage
                        .getLastName()
                        .equals(lastName)
                        &&
                        checkoutInformationPage
                        .getZipCode()
                        .equals(zipCode);

                actualResult =
                        valuesAccepted
                        ? "Accepted"
                        : "Value not accepted";
            }


            //=========================================
            // Row 18
            // Keyboard Navigation
            //=========================================

            else if (row == 18) {

                checkoutInformationPage
                        .focusFirstNameField();

                checkoutInformationPage
                        .focusLastNameField();

                checkoutInformationPage
                        .focusZipCodeField();

                checkoutInformationPage
                        .focusContinueButton();

                actualResult =
                        "Keyboard navigation";
            }


            //=========================================
            // Row 19
            // Continue Using Enter
            //=========================================

            else if (row == 19) {

                checkoutInformationPage
                        .clickContinueUsingEnter();

                checkoutInformationPage
                        .waitForCheckoutOverviewPage();

                actualResult =
                        "Continue using Enter";
            }


            //=========================================
            // Unknown Row
            //=========================================

            else {

                actualResult =
                        "Unknown test row";
            }


            //=========================================
            // Compare Expected vs Actual
            //=========================================

            String expected =
                    normalizeResult(expectedResult);

            String actual =
                    normalizeResult(actualResult);

            if (expected.equalsIgnoreCase(actual)) {
                status = "Pass";
            }


            //=========================================
            // Write Result to Excel
            //=========================================

            writeResultToExcel(
                    row,
                    actualResult,
                    status
            );


            //=========================================
            // TestNG Validation
            //=========================================

            Assert.assertEquals(
                    actual,
                    expected,
                    "Checkout validation failed for row "
                            + row
            );

        } catch (Exception e) {

            // Record execution error in Excel
            actualResult =
                    "Execution error: "
                    + e.getClass().getSimpleName();

            status = "Fail";

            writeResultToExcel(
                    row,
                    actualResult,
                    status
            );

            // Keep the real failure in TestNG
            Assert.fail(
                    "Checkout test execution failed for row "
                            + row
                            + ": "
                            + e.getMessage(),
                    e
            );
        }
    }
    
    
    
    
    
    
    
    
    
    
}
