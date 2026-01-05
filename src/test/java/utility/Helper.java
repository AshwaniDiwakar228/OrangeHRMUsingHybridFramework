package utility;


import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Helper {

	public static void capturedScreenShot(WebDriver driver, String screenShotName) {
		  try
		  {
			TakesScreenshot ts=(TakesScreenshot) driver;
			   File source =ts.getScreenshotAs(OutputType.FILE);
			   FileUtils.copyFile(source, new File("./ScreenShots/SauceLabs_"+screenShotName+ getCurrentDateTime() +".png"));
			   System.out.println("Captured ScreenShot - ON Failure");
		  }
		  catch (Exception e)
		  {
			  System.out.println("Exception while Taking ScreenShot"+e.getMessage());
		  }
	}
	public static String getCurrentDateTime() {
		DateFormat customFormat=new SimpleDateFormat("MM_dd_yyyy_hh_mm_ss");
		Date currentdate=new Date();
		return customFormat.format(currentdate);
	}
}
