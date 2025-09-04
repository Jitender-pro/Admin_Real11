package com.admin.pageobject;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddQuiz {
    WebDriver driver;

    public AddQuiz(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

   
    @FindBy(xpath = "//div[@class=\"scrollbar-container sidebar-nav ps ps-container ps--active-y\"]/ul/li[22]")
    private WebElement quizTime;

    @FindBy(xpath = "//div[@class=\"card-header\"]/span/a[1]")
    private WebElement addQuiz;
    
    @FindBy(xpath = "//div[@class='card-body']/form/div[1]/select/option[2]")
    private WebElement selectSport;
    
    @FindBy(xpath = "//div[@class='card-body']/form/div[2]/select/option[3]")
    private WebElement selectMatch;
    
    @FindBy(xpath = "//input[@id='quiz_intervel']")
    private WebElement quizInterval;
    
    @FindBy(xpath = "//input[@id='quiz_comment']")
    private WebElement quizComment;
    
    @FindBy(xpath = "")
    private WebElement quizStartTime;
    
    @FindBy(xpath = "")
    private WebElement quizContest;
    
    @FindBy(xpath = "//button[@class='btn btn-primary']")
    private WebElement createQuiz;
    
    

   

    public void clickQuizTime() {
    	quizTime.click();
    }

    public void clickAddQuiz() {
    	addQuiz.click();
    }


}
