package com.qabrains.base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.qabrains.page.LoginPage;
import com.qabrains.utils.ConfigReader;

public class BaseClass {
	
	protected WebDriver driver;
	protected String baseUrl;
	
	protected ConfigReader config = new ConfigReader();

	@BeforeMethod
	@Parameters("browser")
	public void setup(String browser) {
	
		baseUrl = config.getProperty("url");

	    if (browser.equalsIgnoreCase("chrome")) {

	        ChromeOptions options = new ChromeOptions();//Disable popup messages
	        options.addArguments("--disable-notifications");
	        
	     // Disable Password Manager
	        Map<String, Object> prefs = new HashMap<>();
	        prefs.put("credentials_enable_service", false);
	        prefs.put("profile.password_manager_enabled", false);
	        prefs.put("profile.password_manager_leak_detection", false);

	        options.setExperimentalOption("prefs", prefs);

	        driver = new ChromeDriver(options);

	    } else if (browser.equalsIgnoreCase("firefox")) {

	        driver = new FirefoxDriver();

	    } else if (browser.equalsIgnoreCase("edge")) {

	        driver = new EdgeDriver();

	    } else {

	        throw new IllegalArgumentException(
	                "Invalid browser: " + browser); //throws exception if any unsupported browser provided
	    }

	    driver.manage().window().maximize();

	    driver.get(baseUrl);
	}

	protected  void loginToApplication() {
		
		
	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.login(
	            config.getProperty("username"),
	            config.getProperty("password")
		);
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {

	    if (driver != null) {

	        driver.quit();
	    }
	}


}
