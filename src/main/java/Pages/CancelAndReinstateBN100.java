package Pages;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import PageObjects.CancelReinstateBN100PO;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.*;

public class CancelAndReinstateBN100 extends UtilClass
{
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
	public String StringEndEffectiveDate, StringExpEffectiveDate, currSno, BasePremiumwithDollar, RemoveDollar, BasePremium, ProbBasePremium, Probpremium, LiabilityPremium;
	List<WebElement> RowDropDownDisplayed, DateValidationMsg, CancelEffDateMsg, EndoEffDateCount, EndoCount = new ArrayList<WebElement>();
	int currRow, Count, loopTime, loop = 0, i;
	double CancelBasePremiumFromExcel, LiabilityBasePremiumFromExcel, AddedBasePremium, BasePremiumFromUI, IntBasePremium = 0;
	Actions action = new Actions(driver);
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
	
	public CancelAndReinstateBN100(WebDriver driver) 
	{
		this.driver = driver;
	}
	
	public void CanceReinstateHandler(HashMap<String,String> inputData, CancelReinstateBN100PO CanceBNPO) throws IOException
	{
		pageLoadWait(driver);
		waitToBeVisible(driver, CanceBNPO.PolEffDate);
		StringEndEffectiveDate = CanceBNPO.PolEffDate.getText();
		StringExpEffectiveDate = CanceBNPO.PolExpDate.getText();
		click(driver, CanceBNPO.EndoNavBar);
		pageLoadWait(driver);
		waitInSeconds(driver, 3);
		
		try
		{
			scrollToEnd(driver, CanceBNPO.AddEndoBtn);
		}
		catch(Exception e)
		{
			System.out.println("Endorsement is InProgress");
		}
		
		waitToBeVisible(driver, CanceBNPO.EndoNavBar);
		currSno = inputData.get("Sno");
		currRow = Integer.parseInt(currSno);
			
		for(i = 1; i <= 5 ; i++)
		{	
			System.out.println("The value of i = "+i);
			EndoCount.addAll(driver.findElements(By.xpath("(//tr[contains(@class,'FocusAnchor_endorsementlist_dataList')])["+i+"]")));
		}
		
		Count = EndoCount.size();
		System.out.println("No of Endorsement = " + Count);
		
		RowDropDownDisplayed = driver.findElements(By.xpath("(//div[@aria-haspopup='listbox' and text()='5'])[2]"));
		
		if(!RowDropDownDisplayed.isEmpty())
		{	
			ClickAndAselectDropDown(driver, CanceBNPO.RowDropDown, CanceBNPO.DropDownNo);
		}
		else
		{
			System.out.println("No issued endorsements available");
		}	
		
		pageLoadWait(driver);
		if(Count >= 1)
		{	
			loopTime = Count;
			for(loop = 1 ; loop <= loopTime ; loop++)
			{	
				System.out.println("Policy got endorsed");
				EndoEffDateCount = driver.findElements(By.xpath((String)CanceBNPO.EndoEffDate(true,Count))); 
				if(EndoEffDateCount.isEmpty())
				{
					Count = Count - 1;
				}	
			}	
			StringEndEffectiveDate = ((WebElement)CanceBNPO.EndoEffDate(false,Count)).getText();
		}	
		else
		{
			System.out.println("Policy not endorsed");
		}
				
		scrollToElement(driver, CanceBNPO.RenewalNavBar);
		click(driver, CanceBNPO.CancelNavBar);
		pageLoadWait(driver);
		action.moveToElement(CanceBNPO.PremiumHeader).perform();		
		WebElement body = driver.findElement(By.tagName("body"));
        action.moveToElement(body, 0, 0).perform();

		BasePremiumwithDollar = CanceBNPO.BasePremiumElement.getText();
		RemoveDollar = BasePremiumwithDollar.replace("$", "").replace(",", "");
		BasePremium = inputData.get("CancelBasePremium");
		ProbBasePremium = inputData.get("CancelBaseLiabPremium");

		CancelBasePremiumFromExcel = Double.parseDouble(BasePremium);
		LiabilityBasePremiumFromExcel = Double.parseDouble(ProbBasePremium);
		AddedBasePremium = CancelBasePremiumFromExcel + LiabilityBasePremiumFromExcel;			
		BasePremiumFromUI = Double.parseDouble(RemoveDollar);
		IntBasePremium = 0;	
		
		if(AddedBasePremium > BasePremiumFromUI)
		{
			IntBasePremium = BasePremiumFromUI;
			CancelBasePremiumFromExcel = LiabilityBasePremiumFromExcel = IntBasePremium / 2 ;
		}				
		
		 Probpremium = String.valueOf(CancelBasePremiumFromExcel);
		 LiabilityPremium = String.valueOf(LiabilityBasePremiumFromExcel);
		
			ExcelOperations.writeData(currRow, "Cancel is in In Progress");
		
			LocalDate EndorsementEffectiveDate = LocalDate.parse(StringEndEffectiveDate, formatter);
			
			LocalDate PolicyExpiryDate = LocalDate.parse(StringExpEffectiveDate, formatter);
						
			String CancelEffDateInput = inputData.get("CancelEffectiveDate");
			
			LocalDate date = LocalDate.parse(CancelEffDateInput, formatter);
			
			String CEffDate = date.format(formatter);
			
			LocalDate CancelEffectiveDate = LocalDate.parse(CancelEffDateInput, formatter);		
			
			System.out.println("EndorsementEffectiveDate = " + EndorsementEffectiveDate + "CancelEffectiveDate = " + CancelEffectiveDate);
			
			if(EndorsementEffectiveDate.isAfter(CancelEffectiveDate) || EndorsementEffectiveDate.isEqual(CancelEffectiveDate))
			{
				CancelEffectiveDate = EndorsementEffectiveDate.plusDays(1);
				CEffDate = CancelEffectiveDate.format(formatter);
			}
			
			LocalDate CffDate = LocalDate.parse(CEffDate, formatter);
			
			if(CffDate.isAfter(PolicyExpiryDate))
			{
				CffDate = PolicyExpiryDate.minusDays(5);
				if(EndorsementEffectiveDate.isBefore(CffDate))
				{
					CffDate = EndorsementEffectiveDate;
				}	
			}				
			String CancelStringEffDate = CffDate.format(formatter);
			scrollToEnd(driver, CanceBNPO.CancelProceedBtn);
			System.out.println("Cancel EffectiveDate as string" + CancelStringEffDate);
			dropDownFunction(driver, CanceBNPO.CancelType, inputData.get("CancelType"));
			pageLoadWait(driver);
			waitInSeconds(driver, 3);
			String CancelDateValue;	
		    	
	    	scrollToElement(driver, CanceBNPO.CancelProceedBtn);	
	    	click(driver, CanceBNPO.CancelRateInput);	
	    	waitInSeconds(driver, 3);
			
			waitInSeconds(driver, 2);
			pageLoadWait(driver);
			dropDownFunction(driver, CanceBNPO.CancelReason, inputData.get("CancelReason"));
			pageLoadWait(driver);
			waitInSeconds(driver, 2);
			
			if(inputData.get("CancelType").equals("MinimumEarnedPremium"))
			{	
				enterData(driver, CanceBNPO.MEPInput, "15");
				pageLoadWait(driver);
			}
			
			scrollToEnd(driver, CanceBNPO.CancelProceedBtn);			
			if(inputData.get("CancelType").equals("ShortRate"))
	    	{			
				for(int i = 1; i < 3 ; i++)
				{
					String PropertyPremium = CanceBNPO.PropPremiumInput.getAttribute("value");
					String LiabPremium = CanceBNPO.LiabPremiumInput.getAttribute("value");
					if(!PropertyPremium.equals(Probpremium) || !LiabPremium.equals(LiabilityPremium))
					{	
						actions(driver).click(CanceBNPO.PropPremiumInput).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();
			    		actions(driver).click(CanceBNPO.LiabPremiumInput).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();						
						
						enterData(driver,CanceBNPO.PropPremiumInput, Probpremium);
						enterData(driver, CanceBNPO.LiabPremiumInput, LiabilityPremium);
					}
				}		    		
				pageLoadWait(driver);
	    	}
						
			boolean LoopFlag = true;
			while(LoopFlag)
			{
				CancelDateValue = CanceBNPO.CancelEffDate.getAttribute("value");
				DateValidationMsg = driver.findElements(By.xpath("//*[text()='Enter a valid date']"));
				CancelEffDateMsg = driver.findElements(By.xpath("//*[text()='Cancellation effective date cannot be outside of the policy term.']"));
				
				if(!CancelDateValue.equals(CancelStringEffDate) || !DateValidationMsg.isEmpty() || !CancelEffDateMsg.isEmpty())
				{	
		    		actions(driver).click(CanceBNPO.CancelEffDate).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();			    	
			    	pageLoadWait(driver);	
			    	enterData(driver, CanceBNPO.CancelEffDate, CancelStringEffDate);
			    	pageLoadWait(driver);
				}
				else
				{
					LoopFlag = false;
				}	
				waitInSeconds(driver, 3);
				CanceBNPO.CancelRateInput.click();
			}
			
			scrollToElement(driver, CanceBNPO.CancelProceedBtn);
			click(driver, CanceBNPO.CancelProceedBtn);
			pageLoadWait(driver);
			waitInSeconds(driver, 3);
			
			try
			{
				waitToBeVisible(driver, CanceBNPO.CancelSummaryText);
			}
			catch(Exception e)
			{
				click(driver, CanceBNPO.CancelProceedBtn);
				pageLoadWait(driver);
				waitInSeconds(driver, 3);
			}
			
			scroll(driver, CanceBNPO.FooterXpath);
			scrollToElement(driver, CanceBNPO.IssueCanceBtn);
			click(driver, CanceBNPO.IssueCanceBtn);
			
			pageLoadWait(driver);
			waitToBeVisible(driver, CanceBNPO.EndoNavBar);
			scrollToEnd(driver, CanceBNPO.RenewalNavBar);
			click(driver, CanceBNPO.CancelNavBar);
			scrollToEnd(driver, CanceBNPO.ReqReiBtn);
			dropDownFunction(driver, CanceBNPO.ReiReason, inputData.get("ReinstateReason"));
			pageLoadWait(driver);
			waitInSeconds(driver, 3);
			click(driver, CanceBNPO.ReqReiBtn);
			pageLoadWait(driver);
			
			try
			{
				scroll(driver, CanceBNPO.FooterXpath);
				scrollToElement(driver, CanceBNPO.ReiPolBtn);
			}
			catch(Exception e)
			{
				waitInSeconds(driver, 3);				
				scrollToElement(driver, CanceBNPO.ReiPolBtn);
			}
			
			click(driver, CanceBNPO.ReiPolBtn);
			pageLoadWait(driver);
			waitToBeVisible(driver, CanceBNPO.EndoNavBar);
			String QuoteNo = inputData.get("QuoteNum");

			System.out.println("CancelAndReinstatedSuccessfully = "+QuoteNo);
		}	
}
