package Pages;

import java.io.File;
import java.io.IOException;
import java.util.*;
import org.openqa.selenium.*;
import Utils.*;
import PageObjects.BindIssuePO;
import Base.BaseClass;
import Pages.SubjectivityQuote;

public class BindIssue extends UtilClass
{

	WebDriver driver;
	
	HomePage home = new HomePage(driver);
	
	public BindIssue(WebDriver driver) 
	{
		this.driver = driver;
	}
		
	public void BindAndIssue(HashMap<String,String> inputData, BindIssuePO BindPO) throws IOException
	{
		waitToBeClickable(driver, BindPO.BindRequestBtn);
		click(driver, BindPO.BindRequestBtn);
		System.out.println("BindRequestBtn Clicked");
		waitInSeconds(driver, 5);
		waitToBeVisible(driver, BindPO.IssueBinderBtn);		
		waitToBeClickable(driver, BindPO.IssueBinderBtn);
		click(driver, BindPO.IssueBinderBtn);
		
		pageLoadWait(driver);
		
		issueBinderPage(inputData, BindPO);
		
		pageLoadWait(driver);	
				
		waitToBeVisible(driver, BindPO.IssuePolBtn);		

		scrollToCenter(driver, BindPO.PBoundChkListSave);
		waitInSeconds(driver, 5);

		for(int i = 1; i <= 5 ; i += 2)
		{
			WebElement ele = driver.findElement(By.xpath("(//div[contains(@class,'PostBoundCheckList')]//input[@type='radio'])["+i+"]"));			
			ele.click();
		}
		
		waitInSeconds(driver, 3);
		
		click(driver,BindPO.PBoundChkListSave);
		
		scrollUp(driver, BindPO.DocText);
		click(driver, BindPO.IssuePolBtn);
		pageLoadWait(driver);
				
		click(driver, BindPO.IssuePolBtn);
		pageLoadWait(driver);
		
		waitInSeconds(driver, 35);
		String PolicyNumber = BindPO.PolNoHeader.getText();
		System.out.println("PolicyNumber = " +PolicyNumber);
		String currSno = inputData.get("Sno");
		int currRow = Integer.parseInt(currSno);
		ExcelOperations.writeData(currRow,PolicyNumber);
	}		

	public void issueBinderPage(HashMap<String,String> inputData, BindIssuePO BindPO)
	{
		try 
		{
			List<WebElement> ClearanceVlidation = driver.findElements(By.xpath("//label[@id='Clearancemessage_label']"));

		if(!ClearanceVlidation.isEmpty())
			{
				BindPO.ClearanceCheckBox.click();
				pageLoadWait(driver);
			}	
		}
		catch(IndexOutOfBoundsException e)
		{
			System.out.println("Clearance not available");
		}		
		
		if(inputData.get("OfficeName").equals("Houston"))
		{	
			dropDownFunction(driver, BindPO.ContractSelection, inputData.get("IssueBinderContract"));
			loaderValidation(driver);
			
//			String CovAValue = BindPO.PolicyNoInput.getAttribute("value");
//			if(CovAValue.contains("CPLQ"))
//			{	
//				scroll(driver, BindPO.CreateBindCoverLetter);
//			}
//			else
//			{
//		    	actions(driver).click(BindPO.PolicyNoInput).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();
//				enterData(driver, BindPO.PolicyNoInput, "NB"+inputData.get("Test_case_id"));
//			}
		}
		
		List<WebElement> NameAvailability = driver.findElements(By.xpath("//input[@name='PrincipalFirstName']"));	
		
		if(!NameAvailability.isEmpty())
		{
			enterData(driver, BindPO.ContactFname, inputData.get("Insured_FirstName"));
			enterData(driver, BindPO.ContactLname, inputData.get("Insured_LastName"));
		}	
				
		try
		{
			
			List<WebElement> InsAvailability = driver.findElements(By.xpath("//div[@id = 'InspectionType']"));			
			
			if(!InsAvailability.isEmpty())
			{	
				scroll(driver, BindPO.InsDropDown);
				dropDownFunction(driver,BindPO.InsDropDown,inputData.get("InspectionType"));
			}
		}
		catch(IndexOutOfBoundsException e)
		{
			System.out.println("Inspection not available");
		}
		
		pageLoadWait(driver);
		scroll(driver, BindPO.CreateBindCoverLetter);
		click(driver, BindPO.CreateBindCoverLetter);

//        pageLoadWait(driver);
//
//        waitToBeVisible(driver, BindPO.PolTxt);
//        scrollActions(driver, BindPO.EmailTag);
//
//        for(int i = 2 ; i <= 5 ; i++)
//        {
//            List<WebElement> element = driver.findElements(By.xpath("//div[contains(@class,'Documents__wrapperClass ')]//table//tbody//tr["+i+"]//button"));
//
//            if(!element.isEmpty())
//            {
//                element.get(0).click();
//                waitInSeconds(driver, 3);
//            }
//            else
//            {
//                break ;
//            }
//        }
//
//
//        String temporaryFolder = BaseClass.tempFolder;
//        String finalfolderPath = SubjectivityQuote.finalFolderPath;
//
//        File temp = new File(temporaryFolder);
//        File[] listOfFiles = temp.listFiles();
//
//        try {
//            if (listOfFiles.length > 0) {
//                for (int i = 0; i < listOfFiles.length; i++) {
//                    if (listOfFiles[i].getName().contains(".pdf")) {
//                        File latestFile = listOfFiles[i];
//                        System.out.println("Latest File Name is : " + latestFile.getName());
//                        latestFile.renameTo(new File(finalfolderPath + "/" + latestFile.getName()));
//                        System.out.println(Arrays.toString(listOfFiles));
//                    }
//                }
//            }
//        } catch (Exception e) {
//            System.out.println("No files found");
//        }

    }
}
