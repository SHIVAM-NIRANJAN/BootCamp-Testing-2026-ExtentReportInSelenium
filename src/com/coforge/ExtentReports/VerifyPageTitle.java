package com.coforge.ExtentReports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.coforge.library.Reusability;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class VerifyPageTitle {
	WebDriver driver;
	ExtentReports report;
	ExtentTest logger;
	
	@Test
	public void VerifyPageTitle1() {
		report = new ExtentReports("C:\\Testing Complete Material\\Selenium\\ExtentReports\\ExtentReports.html");
		logger = report.startTest("Varify Page Title Using Assert");
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		logger.log(LogStatus.INFO,"Browser Launch Sucessfull");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("user-name")).sendKeys("Standard-user");
		logger.log(LogStatus.INFO,"Enter a user in Editbox ");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		logger.log(LogStatus.INFO,"Enter password in editbox");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		logger.log(LogStatus.INFO,"click on the sign-in button");
		Assert.assertTrue(driver.getTitle().contains("Swag Labs"),
				"user not able to login sucessfull - Invalid Credentials");
		System.out.println("User able to login sucessfully - Valid Credentials");
		logger.log(LogStatus.PASS,"User Sucessfully Login Apllication");	
		
	}

	
	@AfterMethod
	
	public void tearDown(ITestResult result) {
		if(result.getStatus()==ITestResult.FAILURE) {
		String screenShotpath = Reusability.getCurrentDateTime();
		logger.log(LogStatus.FAIL, screenShotpath);
	}
	report.endTest(logger);
	report.flush();
	driver.get("C:\\Testing Complete Material\\Selenium\\ExtentReports\\ExtentReports.html");
	
	
	}
}
