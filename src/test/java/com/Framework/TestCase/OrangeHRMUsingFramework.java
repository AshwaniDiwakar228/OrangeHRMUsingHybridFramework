package com.Framework.TestCase;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Framework.Pages.BaseClass;
import com.Framework.Pages.LoginPage;

import utility.ExcelDataReader;

public class OrangeHRMUsingFramework extends BaseClass{
	
	@Test
	public void LoginApp() throws InterruptedException {
		
		ExcelDataReader excel = new ExcelDataReader();
		excel.getStringData("Sheet1", 0, 0);
		
		LoginPage loginhrm = PageFactory.initElements(driver, LoginPage.class);
		loginhrm.loginHRM(excel.getStringData("Sheet1", 0, 0), excel.getStringData("Sheet1", 0, 1));
		Thread.sleep(10000);
		
		
	}

	
	
	
	
	
}