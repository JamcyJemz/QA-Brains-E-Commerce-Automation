package com.qabrains.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qabrains.base.BaseClass;
import com.qabrains.dataprovider.LoginDataProvider;
import com.qabrains.page.LoginPage;
import com.qabrains.utils.ExcelUtils;

public class LoginDataDrivenTest extends BaseClass {

	private LoginPage loginPage;
    private ExcelUtils excel;

    //=================================================
    // Initialization
    //=================================================

    @BeforeMethod
    public void initialize() throws Exception {

        loginPage = new LoginPage(driver);

        excel = new ExcelUtils("src/test/resources/TestData.xlsx");
    }

    //=================================================
    // Cleanup
    //=================================================

    @AfterMethod
    public void resetApplication() {

        if (loginPage.isLoggedIn()) {

            loginPage.logout();
        }
    }

    //=================================================
    // Data Driven Login Test
    //=================================================

    @Test(
            dataProvider = "loginData",
            dataProviderClass = LoginDataProvider.class
    )
    public void verifyLoginUsingExcel(
            int row,
            String email,
            String password,
            String expectedResult)
            throws Exception {

        loginPage.login(email, password);

        loginPage.waitForLoginResult();

        String actualResult =
                loginPage.getLoginResult();

        String expected =
                normalizeResult(expectedResult);

        String actual =
                normalizeResult(actualResult);

        String status;

        if (expected.equalsIgnoreCase(actual)) {

            status = "Pass";

        } else {

            status = "Fail";
        }

        excel.writeData(
                row,
                3,
                actualResult
        );

        excel.writeData(
                row,
                4,
                status
        );

        excel.saveWorkbook();

        Assert.assertEquals(
                actual,
                expected,
                "Login validation failed."
        );
    }
    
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


}
