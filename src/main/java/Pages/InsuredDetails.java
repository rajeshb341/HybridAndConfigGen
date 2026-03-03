package Pages;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import PageObjects.InsuredPO;
import Pages.HomePage;

import Utils.UtilClass;

public class InsuredDetails extends UtilClass{
	
	
	WebDriver driver;
	HomePage home = new HomePage(driver);
	
	public InsuredDetails(WebDriver driver) 
	{
		this.driver = driver;
	}
	
	public void fillInsuredDetails(HashMap<String,String> inputData, InsuredPO InsPO) throws InterruptedException {
		pageLoadWait(driver);	
		
		loaderValidation(driver);
		
		try
		{
			selectAddress(driver,InsPO.LocationAddress,inputData.get("Insured_Address"),InsPO.LocationAddress);
		}
		catch(Exception e)
		{
			System.out.println("Stale Element found in UI");
		}
		
		loaderValidation(driver);
		
		enterData(driver, InsPO.AddLine2, inputData.get("Add_Line_2"));
		
		String LocationAddLine = InsPO.AddLine2.getAttribute("value");

		System.out.println("LocationAddLine :"+LocationAddLine);
		if(LocationAddLine.contains(inputData.get("Add_Line_2")))
		{	
			scrollActions(driver, InsPO.phNo);
			
			if(inputData.get("OfficeName").equals("Houston"))
			{
                Thread.sleep(2000);
				InsPO.ConfigMarketRB.click();
			}
			else
			{
                Thread.sleep(2000);
				InsPO.HybridgMarketRB.click();
			}	
			loaderValidation(driver);
		}	
		else
		{
			waitInSeconds(driver, 3);
			enterData(driver, InsPO.AddLine2, inputData.get("Add_Line_2"));
			scrollActions(driver, InsPO.phNo);
			loaderValidation(driver);
		}
			
		
//		InsPO.MailingAddressYesOrNo.click();
//		waitToBeVisible(driver, InsPO.MailingAddressSuggestion(inputData.get("MailingAddressYesOrNo")));
//		InsPO.MailingAddressSuggestion(inputData.get("MailingAddressYesOrNo")).click();
		dropDownFunction(driver, InsPO.MailingAddressYesOrNo, inputData.get("MailingAddressYesOrNo"));
		loaderValidation(driver);
		if(inputData.get("MailingAddressYesOrNo").equals("No"))
		{
			scrollAndMove(driver, InsPO.InsPrevMailAddress);
			enterData(driver, InsPO.InsPrevMailAddress, inputData.get("InsuredPreviousMailingAddress"));
			loaderValidation(driver);
		}	
			
		scrollToEnd(driver, InsPO.InsTileNextBtn);
		click(driver, InsPO.InsTileNextBtn);	
	}
}