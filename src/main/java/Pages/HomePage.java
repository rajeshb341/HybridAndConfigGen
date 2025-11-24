package Pages;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.*;


import Utils.UtilClass;

public class HomePage extends UtilClass {
	WebDriver driver;
	
	public static String offName;
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Home']")
	WebElement homeBtn;
	
	@FindBy(xpath="//button[@name='Change']")
	WebElement changeBtn;
	
	@FindBy(xpath="//input[@name='EntitledOffice']")
	WebElement officeBtn;
	
	@FindBy(xpath="//input[@name='AssignedUnderwriter']")
	WebElement underwriterdropdown;
	
	@FindBy(xpath="//button[@name='Update']")
	WebElement updateBtn;
			
	public void selectOfficeDetails(HashMap<String,String> inputData) throws InterruptedException, IOException
	{
		pageLoadWait(driver);
		
			click(driver,homeBtn);
			waitInSeconds(driver, 2);
		if(inputData.get("Sno").equals("1"))
		{
				click(driver, changeBtn);
				pageLoadWait(driver);	
				offName = inputData.get("OfficeName");
				
					selectOffice(driver, officeBtn, offName);
				
				noListDropdown(driver,underwriterdropdown,inputData.get("AssignedUnderwriter"));
			    click(driver, updateBtn);  
		}   
	}
}