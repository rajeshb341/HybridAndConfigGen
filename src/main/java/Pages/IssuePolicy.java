package Pages;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.UtilClass;

public class IssuePolicy extends UtilClass {
	WebDriver driver;
	public IssuePolicy(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@name='BindRequest']")
	WebElement bindReq;
	
	@FindBy(xpath="//button[@name='IssueBinder']")
	WebElement issueBinder;
	
	@FindBy(xpath="//input[@name='PolicyNumber']")
	WebElement policyNo;
	
	@FindBy(xpath="//input[@name='PhoneNumber']")
	WebElement phNo;
	
	@FindBy(xpath="//button[@name='IssuePolicy']")
	WebElement issuePolicy;
	
	@FindBy(xpath="//a[text()='Home']")
	WebElement homelink;
	
	public void issuePolicy(HashMap<String,String> inputData) {
		pageLoadWait(driver);
		click(driver,bindReq);
		pageLoadWait(driver);
		click(driver,issueBinder);
		pageLoadWait(driver);
		String PolicyNumber = "Pol_"+inputData.get("Insured_FirstName");
		
		enterData(driver,policyNo,PolicyNumber);
		enterData(driver,phNo,"1111111111");
		
		click(driver,issueBinder);
		pageLoadWait(driver);
		
		click(driver,issuePolicy);
		pageLoadWait(driver);
		
		click(driver,homelink);		
	}
}
