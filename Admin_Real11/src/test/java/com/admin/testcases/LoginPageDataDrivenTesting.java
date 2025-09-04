package com.admin.testcases;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.admin.pageobject.LoginPage;
import com.admin.utilities.ReadExcelFile;


public class LoginPageDataDrivenTesting extends BaseClass {
	@Test(dataProvider = "LoginDataProvider")
		public void Login_page(String email, String password, String expectedUsername) throws InterruptedException, IOException {
			logger.info("***************TestCase Verify Login Start*****************"); 
			
			Thread.sleep(2000);
	        LoginPage Lp = new LoginPage(driver);
	      
			Lp.enterEmailId(email);
			Thread.sleep(1000);
	
			Lp.enterPassword(password);
			Thread.sleep(1000);
	
			Lp.clickOnLoginButton();
			Thread.sleep(1000);
			captureScreenShot(driver, "LoginError_InvalidEmail");
			
	
			LoginPage regUser = new LoginPage(driver);
			String userName = regUser.getUserName();
	        if(userName.equals(expectedUsername))
			{
				
				logger.info("VerifyLogin - Passed");
				Assert.assertTrue(true);
			
			}
			else
			{
				logger.info("VerifyLogin - Failed");
				//captureScreenShot(driver,"VerifyLogin");
				Assert.assertTrue(false);
				
	
			}       
	        
	        Lp.clickOnProfileIcon();
	        Thread.sleep(2000);
	        logger.info("Clicked on Profile");
	        
	        Lp.clickOnLogoutButton();
	        Thread.sleep(2000);
	        logger.info("Clicked on Logout Button");
	
			logger.info("***************TestCase Verify Login ends*****************"); 
	

}

	@DataProvider(name = "LoginDataProvider")
	public String[][] LoginDataProvider()
	{
		//System.out.println(System.getProperty("user.dir"));
		String fileName = System.getProperty("user.dir") + "\\TestData\\LoginUserData.csv";


		int ttlRows = ReadExcelFile.getRowCount(fileName, "LoginTestData");
		int ttlColumns = ReadExcelFile.getColCount(fileName, "LoginTestData");
	

		String data[][]=new String[ttlRows-1][ttlColumns];

		for(int i=1;i<ttlRows;i++)//rows =1,2
		{
			for(int j=0;j<ttlColumns;j++)//col=0, 1,2
			{

				data[i-1][j]=ReadExcelFile.getCellValue(fileName,"LoginTestData", i,j);
			}

		}
		return data;
	}

}











