package com.admin.testcases;

import java.io.IOException;

import org.testng.annotations.Test;

import com.admin.pageobject.MatchActivatePage;



public class TC_ActivateTheMatch extends BaseClass {
    @Test
    public void Match_Activate() throws InterruptedException, IOException {
        logger.info("***************TestCase Start*****************");

        // Perform login first
        TC_LoginPage login = new TC_LoginPage();
        login.performLogin();
        

        Thread.sleep(1000);
        MatchActivatePage active = new MatchActivatePage(driver);
        
        active.scrollSidebarToBottom(); 
        Thread.sleep(6000);


        active.clickSeriesMatch();
        Thread.sleep(1000);

        active.clickCricketMatch();
        Thread.sleep(3000); 

      //  active.activateTodayMatch(); 

        logger.info("***************TestCase End*****************");
    }
}
