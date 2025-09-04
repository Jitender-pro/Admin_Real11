package com.admin.testcases;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.admin.pageobject.LoginPage;

public class CSV_DataDrivenTesting extends BaseClass {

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

        String userName = Lp.getUserName();
        if (userName.equals(expectedUsername)) {
            logger.info("VerifyLogin - Passed");
            Assert.assertTrue(true);
        } else {
            logger.info("VerifyLogin - Failed");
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
    public String[][] LoginDataProvider() {
        String filePath = System.getProperty("user.dir") + "\\TestData\\LoginUserData.csv";
        List<String[]> dataList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;
            while ((line = br.readLine()) != null) {
                if (isFirstLine) { // Skip header
                    isFirstLine = false;
                    continue;
                }
                String[] fields = line.split(",");
                dataList.add(fields);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        String[][] dataArr = new String[dataList.size()][];
        dataList.toArray(dataArr);
        return dataArr;
    }
}
