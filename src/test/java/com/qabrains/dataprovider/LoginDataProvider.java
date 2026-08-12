package com.qabrains.dataprovider;

import org.testng.annotations.DataProvider;

import com.qabrains.utils.ExcelUtils;

public class LoginDataProvider {
	
	//=================================================
    // Data Provider
    //=================================================

	@DataProvider(name = "loginData")
    public Object[][] getLoginData() throws Exception {

        ExcelUtils excel =
                new ExcelUtils("src/test/resources/TestData.xlsx");

        Object[][] data = excel.getExcelData();

        excel.closeWorkbook();

        return data;
    }

}
