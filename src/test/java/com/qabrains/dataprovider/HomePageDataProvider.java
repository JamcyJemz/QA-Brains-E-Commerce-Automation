package com.qabrains.dataprovider;

import org.testng.annotations.DataProvider;

import com.qabrains.utils.ExcelUtils;

public class HomePageDataProvider {
	
	@DataProvider(name = "sortingSearchData")
	public Object[][] sortingSearchData() throws Exception {

	    ExcelUtils excel =
	            new ExcelUtils(
	                    "src/test/resources/TestData.xlsx",
	                    "SortingSearchData");

	    int rows = excel.getRowCount();

	    Object[][] data = new Object[rows][3];

	    for (int i = 1; i <= rows; i++) {

	        // POI row number
	        data[i - 1][0] = i;

	        // SearchText - Column B
	        data[i - 1][1] = excel.getData(i, 1);

	        // ExpectedResult - Column C
	        data[i - 1][2] = excel.getData(i, 2);
	    }

	    excel.closeWorkbook();

	    return data;
	}

}
