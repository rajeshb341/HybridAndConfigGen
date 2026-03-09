package Pages;

import Base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import Utils.UtilClass;
import PageObjects.SubjecivityQuotePO;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;


public class SubjectivityQuote extends UtilClass
{
	WebDriver driver;
    public static String finalFolderPath = "";
	SubjecivityQuotePO SubPO = new SubjecivityQuotePO(driver);
	HomePage home = new HomePage(driver);
	
	public SubjectivityQuote(WebDriver driver) 
	{
		this.driver = driver;
	}

	public void SubjHandler(SubjecivityQuotePO SubjPO, HashMap<String,String> inputData)
	{
//        pageLoadWait(driver);
//        scrollActions(driver,SubjPO.EmailTag);
//        waitInSeconds(driver, 2);
//
//        try
//        {
//            String tempfolder = BaseClass.tempFolder;
//            System.out.println("Temporary folder path is : " + tempfolder);
//            String folderName = qNo;
//            finalFolderPath = tempfolder + File.pathSeparator + folderName;
//            new File(finalFolderPath).mkdirs();
//            click(driver, SubjPO.QuoteProposalUrl);
//            loaderValidation(driver);
//            waitInSeconds(driver, 2);
//
//            File temp = new File(tempfolder);
//            File[] listOfFiles = temp.listFiles();
//
//            if(listOfFiles.length > 0)
//            {
//                for(int i = 0; i < listOfFiles.length; i++)
//                {
//                    if(listOfFiles[i].getName().contains(".pdf"))
//                    {
//                        File latestFile = listOfFiles[i];
//                        System.out.println("Latest File Name is : "+ latestFile.getName());
//                        latestFile.renameTo(new File(finalFolderPath + "/" + latestFile.getName()));
//                        System.out.println(Arrays.toString(listOfFiles));
//                    }
//                }
//            }
//
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }

		pageLoadWait(driver);
		waitToBeClickable(driver, SubjPO.SubjectivitiesToggle);
		click(driver, SubjPO.SubjectivitiesToggle);
		scroll(driver, SubjPO.NoOfSubj);
		ClickAndAselectDropDown(driver, SubjPO.RowDropDown, SubjPO.DropDownNo);
		scrollUp(driver, SubjPO.SubjListWording);
		
		String status = "";
		
		if(inputData.get("OfficeName").equals("Houston"))
		{
			status = "Satisfied";
		}		
		else		
		{
			status = "Completed" ;
		}
		
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", 
			    SubjPO.SubjListWording);

		String TotalSubjCount = SubjPO.NoOfSubj.getText();
		String[] parts = TotalSubjCount.split(" ");
		String lastNumber = parts[2]; 
		int lastNumberInt = Integer.parseInt(lastNumber);
		
		int NoOfPages = lastNumberInt / 15 ;
		
		int remainingValues = lastNumberInt % 15 ;
		
		
			for(int j = 1 ; j <= NoOfPages ; j++)
			{					
				waitToBeVisible(driver, SubjPO.NoOfSubj);
				String TotalSubjPerPage = SubjPO.NoOfSubj.getText();
				scroll(driver, SubjPO.SubjListWording);
				String FPart = TotalSubjPerPage.split(" ")[0];				
				String[] numbers = FPart.split("-");
				
				int FirstNo = Integer.parseInt(numbers[0]);
				int SecNo = Integer.parseInt(numbers[1]);
				
				int RunLogic = (SecNo - FirstNo) + 1 ;				
												
				for(int i = 1 ; i <= RunLogic ; i++)
				{
					System.out.println(i);
					WebElement StatusEle = driver.findElement(By.xpath("(//div[@id='SubjectivityStatus'])["+i+"]"));
					
					click(driver, StatusEle);
					click(driver, SubPO.SubjStatus(driver, status));					
				}
				
				boolean NxtBtn = SubjPO.SubjNxtPage.isEnabled();	
				if(NxtBtn)
				{
					SubjPO.SubjNxtPage.click();
				}	
			}
			
			if(remainingValues > 0)
			{
				for(int j = 1 ; j <= remainingValues ; j++)
				{	
						System.out.println(j);
						WebElement StatusEle = driver.findElement(By.xpath("(//div[@id='SubjectivityStatus'])["+j+"]"));
						
						click(driver, StatusEle);
						click(driver, SubPO.SubjStatus(driver, status));
				}
			}	
			
		waitInSeconds(driver, 10);	
		click(driver, SubjPO.QuoteDetailsPage);			
		pageLoadWait(driver);
	}	
}