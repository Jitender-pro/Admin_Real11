package com.admin.testcases;

import java.io.IOException;
import org.testng.annotations.Test;

import com.admin.pageobject.LoginPage;

public class TC_LogoutPage extends BaseClass {
	@Test
	public void Login_page() throws InterruptedException, IOException {
		logger.info("***************TestCase Verify Login Start*****************");

		// Perform login first
		TC_LoginPage login = new TC_LoginPage();
		login.performLogin();

		Thread.sleep(2000);
		LoginPage Lp = new LoginPage(driver);

		Lp.clickOnProfileIcon();
		Thread.sleep(2000);
		logger.info("Clicked on Profile");

		Lp.clickOnLogoutButton();
		Thread.sleep(2000);
		logger.info("Clicked on Logout Button");

		logger.info("***************TestCase Verify Login ends*****************");

	}
}
