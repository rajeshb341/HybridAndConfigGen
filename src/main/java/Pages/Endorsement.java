package Pages;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import PageObjects.EndorsementPO;
import Utils.*;
import Pages.HomePage;

public class Endorsement extends UtilClass
{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	String PolEffDateString, PolExpDateString, EndoDateFromExcel;
	HomePage home = new HomePage(driver);
	
	public Endorsement(WebDriver driver)
	{
		this.driver = driver;
	}
	
	List<WebElement> InProgressEndoValidation, SaveNxtLoop, RowPerPageAvailability, IssuedEndoCount = new ArrayList<WebElement>();
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
	
	public void EndoHandler(HashMap<String,String> inputData, EndorsementPO EndoPO) throws IOException
	{
		waitToBeVisible(driver, EndoPO.PolLstTxt);
		pageLoadWait(driver);
		waitToBeVisible(driver, EndoPO.PolEffDate);
		PolEffDateString = EndoPO.PolEffDate.getText();
		PolExpDateString = EndoPO.PolExpDate.getText();
		EndoDateFromExcel = inputData.get("EndorsementEffectiveDate");
		LocalDate formattedEffDate, formattedExpDate, formattedExcelDate = null;
		
		formattedEffDate = LocalDate.parse(PolEffDateString, formatter);
		formattedExpDate = LocalDate.parse(PolExpDateString, formatter);
		formattedExcelDate = LocalDate.parse(EndoDateFromExcel, formatter);
				
		click(driver, EndoPO.EndoNavBar);
		pageLoadWait(driver);
		waitToBeVisible(driver, EndoPO.AddEndoBtn);
		scrollToElement(driver, EndoPO.AddEndoBtn);
		Actions actions = new Actions(driver);
		RowPerPageAvailability = driver.findElements(By.xpath("(//div[@aria-haspopup='listbox' and text()='5'])[2]"));
//		LocalDate IssuedEffDate = null;
//		if(!RowPerPageAvailability.isEmpty())
//		{	
//			dropDownFunction(driver, EndoPO.RowExtendDiv, "25");
//			waitInSeconds(driver, 2);
//			for(int i=1; i <= 15; i++)
//			{
//				IssuedEndoCount = driver.findElements(By.xpath("((//div[contains(@class,'elevation5 MuiPaper-rounded')]//table[@aria-label='collapsible table']//tr//td//p[text()='Issued'])["+i+"]//ancestor::td//preceding-sibling::td)[3]"));
//				if(!IssuedEndoCount.isEmpty())
//				{	
//					actions.moveToElement(EndoPO.IssuedEffDate(i)).perform();
//				}				
//				IssuedEndoCount.addAll(IssuedEndoCount);
//			}
//			
//			int j = IssuedEndoCount.size();
//			System.out.println("Number of issued policy = "+ j);
//			String IssuedPolEffDate = "01/01/2020";
//			if(j != 0)
//			{	
//				scrollUp(driver, EndoPO.RowExtendDiv);
//				IssuedPolEffDate = (EndoPO.IssuedEffDate(j)).getText();
//				System.out.println("Able to get text");
//			}
//			IssuedEffDate = LocalDate.parse(IssuedPolEffDate, formatter);
//		}
		
		if(formattedExcelDate.isAfter(formattedExpDate) || formattedExcelDate.isBefore(formattedEffDate))
		{
			formattedExcelDate = formattedExpDate.minusDays(5);
//			if(IssuedEffDate != null)
//			{	
//				if(formattedExcelDate.isBefore(IssuedEffDate))
//				{
//					formattedExcelDate = IssuedEffDate.plusDays(5);
//				}
//			}
		}	
		
		String EndorsementEffectiveDate = formattedExcelDate.format(formatter);
				
		int j = 1;
		
		for(j = 1; j <= 15; j++)
		{	
			InProgressEndoValidation = driver.findElements(By.xpath((String)EndoPO.EndoQuoteNumClick(true, j)));
			if(!InProgressEndoValidation.isEmpty())
			{
				break;
			}	
		}
		
		System.out.println("No of endorsements = "+j);
		
			if(!InProgressEndoValidation.isEmpty())
			{
				scrollToElement(driver, EndoPO.AddEndoBtn);
				pageLoadWait(driver);
				actions.moveToElement(((WebElement)EndoPO.EndoQuoteNumClick(false, j))).perform();
				waitToBeVisible(driver, ((WebElement)EndoPO.EndoQuoteNumClick(false, j)));
//				click(driver, ((WebElement)EndoPO.EndoQuoteNumClick(false, j)));
				((WebElement)EndoPO.EndoQuoteNumClick(false, j)).click();
				pageLoadWait(driver);
				waitInSeconds(driver, 3);
//				scrollAndMove(driver, EndoPO.EndoSaveBtn);
			}
			else
			{
				scrollToElement(driver, EndoPO.AddEndoBtn);
				System.out.println("No InProgress Endo Found");				
				click(driver, EndoPO.AddEndoBtn);
				pageLoadWait(driver);	
				waitInSeconds(driver, 3);
			}
			
			System.out.println("EndorsementEffectiveDate = "+EndorsementEffectiveDate);
			boolean flag = true;
			
			while(flag && InProgressEndoValidation.isEmpty())
			{		
					String EndoEffDate = EndoPO.EndoEffDateInput.getAttribute("value");
		    		if(!EndoEffDate.contains(EndorsementEffectiveDate) || EndoEffDate.isEmpty())
		    		{
		    	    	actions(driver).click(EndoPO.EndoEffDateInput).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();
		    			waitInSeconds(driver, 2);
		    	    	enterData(driver, EndoPO.EndoEffDateInput, EndorsementEffectiveDate);
		    		}
		    		else
		    		{
		    			flag = false;
		    		}
				
			}
			
			int i = 0;
			if(InProgressEndoValidation.isEmpty())
			{	
				enterData(driver, EndoPO.EndoEffDateInput, EndorsementEffectiveDate);
				waitInSeconds(driver, 2);				
	//			scrollAndMove(driver, EndoPO.EndorsementType);
				dropDownFunction(driver, EndoPO.EndorsementType, inputData.get("TypeOfEndorsement"));
				waitInSeconds(driver, 2);
				if(inputData.get("OfficeName").equals("Houston"))
				{	
					EndoPO.MonetoryRadioBtn(inputData.get("MonetoryOrNot")).click();
				}
				 i = 0;
				
				if(!InProgressEndoValidation.isEmpty())
				{	
					click(driver, EndoPO.EndoSaveBtn);
					pageLoadWait(driver);
					click(driver, EndoPO.EndoInsDetail);
				}
				else
				{
					click(driver, EndoPO.EndoProceedBtn);
				}				
				pageLoadWait(driver);	
				waitInSeconds(driver, 3);
			}			
			
			waitToBeVisible(driver, EndoPO.EndoInsSaveNxt);
			
			for(i = 0 ; i <= 6 ; i++)
			{			
				SaveBtnHandler(EndoPO);			
				SaveNxtLoop = driver.findElements(By.xpath("//a[@name='ReviewEndorsementChanges']"));
				if(!SaveNxtLoop.isEmpty())
				{
					System.out.println("For loop broken");
					EndoPO.ReviewEndoBtn.click();
					break;
				}
			}
			
//			enterData(driver, EndoPO.CarEndoInput, inputData.get("CarrierEndoNo"));
//			EndoPO.ReviewEndoBtn.click();
			waitInSeconds(driver, 2);
			pageLoadWait(driver);
			scroll(driver, EndoPO.LooksGoodBtn);
			waitToBeVisible(driver, EndoPO.LooksGoodBtn);
			click(driver, EndoPO.LooksGoodBtn);
			pageLoadWait(driver);
			click(driver, EndoPO.IssueEndorsementBtn);
			pageLoadWait(driver);
			waitInSeconds(driver, 3);
			List<WebElement> SubjValidation = new ArrayList<WebElement>();			
			SubjValidation = driver.findElements(By.xpath("//*[@id='ValidationEndorsement_label']"));
			
			if(!SubjValidation.isEmpty())
			{
				EndoPO.GoToSubjBtn.click();
				pageLoadWait(driver);
				waitInSeconds(driver, 2);
				waitToBeVisible(driver, EndoPO.SubjCheckBox);
				EndoPO.SubjCheckBox.click();
				dropDownFunction(driver, EndoPO.SubjStatusDropDown, "Satisfied");
				pageLoadWait(driver);
				waitInSeconds(driver, 2);
				click(driver, EndoPO.SubjConfirmBtn);
				pageLoadWait(driver);
				waitInSeconds(driver, 2);
				EndoPO.EndoSummary.click();
				pageLoadWait(driver);
				waitInSeconds(driver, 2);
				scroll(driver, EndoPO.IssueEndorsementBtn);
				click(driver, EndoPO.IssueEndorsementBtn);
				pageLoadWait(driver);
				waitInSeconds(driver, 3);
			}	
			
//			String sno = inputData.get("Sno");
//			int serialNo = Integer.parseInt(sno);
//			ExcelOperations.writeData(serialNo, "Policy Endorsed successfully");
			pageLoadWait(driver);
			waitToBeVisible(driver, EndoPO.PolLstTxt);
	}
	
	public void SaveBtnHandler(EndorsementPO EndoPO)
	{		
		List<WebElement> SavtBtnValidation = new ArrayList<WebElement>();
		waitInSeconds(driver, 5);
		SavtBtnValidation = driver.findElements(By.xpath("//*[@name='next']"));			
			int SavbtnSize = SavtBtnValidation.size();
			
				if(SavbtnSize == 1)
				{
					System.out.println("SavtBtnValidation = "+SavtBtnValidation.size());
					((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
					scrollToEnd(driver, EndoPO.EndoInsSaveNxt);
					waitInSeconds(driver, 2);
					scroll(driver, EndoPO.EndoInsSaveNxt);
					click(driver, EndoPO.EndoInsSaveNxt);
				}
				else
				{
					System.out.println("SavtBtnValidation = "+SavtBtnValidation.size());
					((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
					scrollToEnd(driver, EndoPO.EndoCsPageBtn);
					waitInSeconds(driver, 2);
					scroll(driver, EndoPO.EndoCsPageBtn);
					click(driver, EndoPO.EndoCsPageBtn);
				}	
				
		pageLoadWait(driver);
		waitInSeconds(driver, 3);
	}
}