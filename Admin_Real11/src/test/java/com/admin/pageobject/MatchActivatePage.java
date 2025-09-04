package com.admin.pageobject;


import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MatchActivatePage {
    WebDriver driver;

    public MatchActivatePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Page Elements (Private if only used internally)
    @FindBy(xpath = "//div[contains(@class, 'sidebar-nav')]")
    private WebElement sidebarMenu;

    @FindBy(xpath = "//ul/li[.//a[contains(text(),'Series Match')]]/a")
    private WebElement seriesMatchLink;

    @FindBy(xpath = "//ul/li[.//a[contains(text(),'Series Match')]]/ul/li[1]")
    private WebElement cricketMatchLink;

    @FindBy(xpath = "//div[@class='table-responsive']/table/tbody/tr")
    private List<WebElement> matchRows;

    // POM Methods (Public)
    public void scrollSidebarToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight", sidebarMenu);
    }

    public void clickSeriesMatch() {
        seriesMatchLink.click();
    }

    public void clickCricketMatch() {
        cricketMatchLink.click();
    }

	/*
	 * public boolean activateTodayMatch() { String today =
	 * LocalDate.now().toString(); // yyyy-MM-dd
	 * 
	 * for (WebElement row : matchRows) { List<WebElement> cells =
	 * row.findElements(By.tagName("td")); if (cells.size() > 10) { String matchDate
	 * = cells.get(5).getText().trim(); String matchStatus =
	 * cells.get(10).getText().trim();
	 * 
	 * if (matchDate.equals(today) && !matchStatus.equalsIgnoreCase("active")) { try
	 * { WebElement statusBtn = cells.get(10).findElement(By.tagName("button"));
	 * statusBtn.click();
	 * 
	 * WebElement activateOption =
	 * driver.findElement(By.xpath("//a[text()='active']")); activateOption.click();
	 * 
	 * return true; // Activated successfully } catch (Exception e) {
	 * System.out.println("Error activating match: " + e.getMessage()); return
	 * false; } } } } return false; // No activation happened }
	 */
}
