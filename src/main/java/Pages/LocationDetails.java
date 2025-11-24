package Pages;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.UtilClass;

public class LocationDetails extends UtilClass{
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
	public LocationDetails(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@name='CondoYN']")
	WebElement dwellType;
	
	
	@FindBy(xpath="//input[@placeholder='Enter Location Address *']")
	WebElement LocAddress;
	
	@FindBy(xpath="//input[@name='OverrideClearance']")
	WebElement override;
	
	@FindBy(xpath="//input[@name='DtcOverridden']/following::*[local-name()='svg']")
	WebElement overrideSvg;
	
	@FindBy(xpath="//div[@id='Occupancy']")
	WebElement occType;
	
	@FindBy(xpath="//div[@id='NumberOfUnits']")
	WebElement noOfUnits;
	
	@FindBy(xpath="//div[@id='FireHydrantDistance']")
	WebElement fireHydrant;
	
	@FindBy(xpath="//div[@id='FireStationDistance']")
	WebElement fireStation;
	
	@FindBy(xpath="//div[@id='ProtectionClass']")
	WebElement protectClass;
	
	@FindBy(xpath="//div[@id='NumberOfStories']")
	WebElement noOfStories;
	
	@FindBy(xpath="//div[@id='ConstructionType']")
	WebElement constType;
	
	@FindBy(xpath="//input[@name='SquareFt']")
	WebElement sqFt;
	
	@FindBy(xpath="//input[@name='DateBuilt']")
	WebElement yearBuilt;
	
	@FindBy(xpath="//button[@name='SaveBuilding']")
	WebElement saveBtn;
	
	@FindBy(xpath="(//input[@value='No'])[last()]")
	WebElement uwQues;
	
	@FindBy(xpath="//h6[text()='Claims History']")
	WebElement claims;
	
	@FindBy(xpath="//button[@name='SaveUnderwriter']")
	WebElement saveUnderwriter;
	
	@FindBy(xpath="//span[text()='Next']")
	WebElement nxtBtn; 
	
	@FindBy(xpath="//div[@class='Toastify__toast-body']")
	WebElement toastify;
	
	@FindBy(xpath="//input[@name='StreetNumberAddress1']")
	WebElement address;
	
	@FindBy(xpath="//div[contains(@class, 'loader')]")
	WebElement AddressLoader;
	
	@FindBy(xpath="//p[text()='Submission Summary']")
	WebElement SubSummary;
	
	@FindBy(xpath="//label[text()='Submission Number']")
	WebElement SubNoTxt;
	
	@FindBy(xpath="//input[@name='StreetNameAddress2']")
	WebElement AddLine2;
	
	@FindBy(xpath="//*[text()='Distance to Coast (Unit of Measurement)']")
	WebElement DtcTxt;
	
	//input[@name='ChildCareBusinessConducted' and @value='No']
	//input[@name='TypeOfBusinessConducted']
	//input[@name='InsuredEmploy']
	//input[@name='DaycareEnterNumberofAttendingChildren']
	//input[@name='SwimmingPoolOnPremises']
	//input[@name='SwimmingPoolAndFenceType']
	//input[@name='AnimalBitingHistory']
	//input[@name='RiskhaveBurglarBarsQuickReleaseMechanisms']
	//input[@name='ListOnHistoricPlaces']
	//input[@name='TourConducted']
	//input[@name='HighProfileIndividual']
	//input[@name='LocationBeenDeclinedCancelledNonRenewedbyRTSpeciality']
	//input[@name='CancelledByPriorCarrier']
	//input[@name='Reason']
	//input[@name='NotNewPurchasethenCurrentlyLapseinCoverage']
	//input[@name='LastDateOfCoverage']
	//input[@name='Greaterthan100acres']
	//input[@name='DeveloperSpecHome']
	
	public void saveLocation(HashMap<String,String> inputData) throws IOException {
		 
		loaderValidation(driver);
		 waitInSeconds(driver,6);
		 
		 Actions actions = new Actions(driver);
		 
         selectAddress(driver,LocAddress,inputData.get("Insured_Address"),address);

         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.invisibilityOf((AddressLoader)));
//		 try {
//		 clickusingActions(driver,AddressChkboxSvg);	
//		 }catch(NoSuchElementException e) {
//			 click(driver,AddressChkboxSvg);
//		 }
         
		waitInSeconds(driver,2);
		boolean submissionTxt  =  SubNoTxt.isDisplayed();		
		 
		 if(submissionTxt)
		 {
			 click(driver, SubSummary);
		 }	
		 
		 int waitTime = 2;
		enterData(driver, AddLine2, inputData.get("Add_Line2"));	
		waitInSeconds(driver, waitTime);
		 
		scrollActions(driver,constType);
		dropDownFunction(driver,occType,inputData.get("Occupancy_Type"));
		System.out.println("Occupancy");
		
		waitInSeconds(driver, waitTime);
		
		dropDownFunction(driver,noOfUnits,inputData.get("Number_of_Units"));
		System.out.println("noOfUnits");
		
		waitInSeconds(driver, waitTime);
		
		dropDownFunction(driver,fireHydrant,inputData.get("Distance_to_Fire_Hydrant"));
		System.out.println("fireHydrant");
		
		waitInSeconds(driver, waitTime);
		
		dropDownFunction(driver,fireStation,inputData.get("Distance_to_Fire_Station"));
		System.out.println(fireStation);
		
		waitInSeconds(driver, waitTime);
		
		scrollActions(driver,DtcTxt);
		dropDownFunction(driver,protectClass,inputData.get("Protection_Class"));
		System.out.println("protectClass");
		
//		scroll(driver, DtcTxt);
		dropDownFunction(driver,noOfStories,inputData.get("Number_of_Stories"));
		System.out.println("noOfStories");
		
		waitInSeconds(driver, waitTime);
		
//		scrollActions(driver,constType);
		dropDownFunction(driver,constType,inputData.get("Construction_Type"));
		System.out.println("constType");
		
		waitInSeconds(driver, waitTime);
//		scrollActions(driver, DtcTxt);	
    	sqFt.click();		
    	for(int i = 1; i <= 4; i++)
    	{
    		String SquareFeet = sqFt.getAttribute("value");
    		if(!SquareFeet.contains(inputData.get("Sq_Ft")) || SquareFeet.isEmpty())
    		{
    	    	actions(driver).click(sqFt).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();
    			enterData(driver, sqFt, inputData.get("Sq_Ft"));
    		}
    	}	
//    	String YearBuilt = "";
    	waitInSeconds(driver, waitTime);    	
		yearBuilt.click();		
//		for(int i = 1; i <= 4; i++ )
//    	{
//    		 YearBuilt = yearBuilt.getAttribute("value");
//    		if(!YearBuilt.contains(inputData.get("Year_Built")) || YearBuilt.isEmpty())
//    		{
//    	    	actions(driver).click(yearBuilt).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();
//    			enterData(driver, yearBuilt, inputData.get("Year_Built"));
//    		}
//    	}	
		
		while (!yearBuilt.getAttribute("value").isEmpty()) 
		{
			actions.sendKeys(Keys.BACK_SPACE).perform();
			
        }
				
		if(yearBuilt.getAttribute("value").contains(""))
		{
			enterData(driver, yearBuilt, inputData.get("Year_Built"));
		}
		
		waitInSeconds(driver, waitTime);
		scrollToEnd(driver,saveBtn);
		waitToBeVisible(driver,saveBtn);			
		click(driver,saveBtn);	
			
		waitInSeconds(driver,4);
		loaderValidation(driver);
		waitUntilToastifyDisappears(driver,toastify);
		
		waitInSeconds(driver,4);
		
		submissionTxt  =  SubNoTxt.isDisplayed();		
		 
		 if(submissionTxt)
		 {
			 click(driver, SubSummary);
		 }	
		 
		waitInSeconds(driver,3); 
		
		try
		{
			scrollToCenter(driver, saveUnderwriter);
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("saveUnderwriter not found");
		}
		//scrollActions(driver,saveUnderwriter);
		//waitToBeVisible(driver,saveBtn);
		click(driver,saveUnderwriter);
		
		waitInSeconds(driver,4);
		scrollToEnd(driver,nxtBtn); 
		waitToBeVisible(driver,nxtBtn);
		click(driver,nxtBtn);		 
	}
}

