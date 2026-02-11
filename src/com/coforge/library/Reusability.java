package com.coforge.library;

import java.io.File;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;

public class Reusability {
	public static void capturedScreenShot(WebDriver driver ,String screenShotName) {
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(source , new File("./ScreenShots/Easycalculations_"+ screenShotName + getCurrentDateTime() +".png"));
			System.out.println("Captured ScreenShot - By Selenium WebDriver");
		}	catch(Exception e) {
			System.out.println("Exception while taking ScreenShot" + e.getMessage());
		}
		
	}
	public static String getCurrentDateTime() {
		DateFormat customFormat = new SimpleDateFormat("MM_DD_YYYY_HH_MM_SS");
		Date currentdate = new Date(0);
		return customFormat.format(currentdate);
	}

}
