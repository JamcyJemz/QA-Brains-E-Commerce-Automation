package com.qabrains.dataprovider;

import org.testng.annotations.DataProvider;

import com.qabrains.utils.ExcelUtils;

public class CheckoutDataProvider {
	
	//=================================================
    // Data Provider
    //=================================================

    @DataProvider(name = "checkoutData")
    public Object[][] getCheckoutData() throws Exception {

        ExcelUtils excel =
                new ExcelUtils(
                		"src/test/resources/TestData.xlsx",
                        "CheckOut");

        Object[][] data = excel.getCheckoutData();

        excel.closeWorkbook();

        return data;
    }
	


}
