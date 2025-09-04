package com.admin.testcases;

import java.io.IOException;

import org.testng.annotations.Test;

import com.admin.pageobject.LoginPage;

public class TC_LoginPage extends BaseClass {
	@Test

    // ✅ This is the reusable method – no @Test annotation here
    public void performLogin() throws InterruptedException, IOException {
        logger.info("***************Login Started*****************");

        Thread.sleep(2000);
        LoginPage Lp = new LoginPage(driver);

        Lp.enterEmailId(email);
        Thread.sleep(1000);

        Lp.enterPassword(password);
        Thread.sleep(1000);

        Lp.clickOnLoginButton();
        Thread.sleep(1000);

        LoginPage regUser = new LoginPage(driver);
        String userName = regUser.getUserName();

        if (userName.equals("Home")) {
            logger.info("Login - Passed");
        } else {
            logger.info("Login - Failed");
            captureScreenShot(driver, "VerifyLogin");
        }

        logger.info("***************Login Finished*****************");
    }

    // Original @Test method (optional)
    // @Test
    public void Login_page() throws InterruptedException, IOException {
        performLogin();
    }
}
