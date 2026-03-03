package Pages;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ExcelOperations;
import Utils.UtilClass;

public class FindPolicy extends UtilClass{
	
	
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	private static final Logger log = LogManager.getLogger(FindPolicy.class);
	
	public FindPolicy(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Home']")
	WebElement homeBtn;
	
	@FindBy(xpath="(//ul[@class='nav']//li)[3]")
	WebElement FindConsole;
	
	@FindBy(xpath="((//ul[@class='nav']//li)[3]//ul//li)[3]")
	WebElement FindPolicy;

	@FindBy(xpath="//input[@name='PolicyFullNumber']")
	WebElement PolicyNoFilter;
	
	@FindBy(xpath="//input[@name='QuoteFullNumber']")
	WebElement QuoteNoFilter;
	
	@FindBy(xpath="//div[@id='OfficeName']")
	WebElement OfficeFilter;

	@FindBy(xpath="//button[@name='Search']")
	WebElement SearchBtn;
	
	@FindBy(xpath="//button[@name='Search']")
	WebElement SearchResultNotEmpty;
	
	public Object FoundResult(int i, boolean returnType)
	{
		String xpath = "((//td[contains(@class,'MuiTableCell-alignLeft')])["+i+"]//following-sibling::td[3]//p[text()='Issued']//ancestor::td//preceding-sibling::td)[2]";
		if(returnType)
		{				
			return driver.findElement(By.xpath(xpath));
		}
		else
		{
			return xpath;
		}
	}
	
	@FindBy(xpath="//*[text()='Policy List']")
	WebElement PolLstTxt;	
		
	@FindBy(xpath="//p[text()='Rows per page:']")
	WebElement RowPerPage;
	
	public void FindPolicyHandler(HashMap<String,String> inputData) throws IOException
	{		
		scrollUp(driver, homeBtn);
		click(driver, homeBtn);
		waitToBeVisible(driver, FindConsole);
		click(driver, FindConsole);
		waitToBeClickable(driver, FindPolicy);
		click(driver, FindPolicy);
		pageLoadWait(driver);
		waitToBeVisible(driver, OfficeFilter);
		dropDownFunction(driver,OfficeFilter,inputData.get("OfficeName"));	
		pageLoadWait(driver);
		enterData(driver, QuoteNoFilter, inputData.get("QuoteNum"));
//		enterData(driver, PolicyNoFilter, inputData.get("QuoteNum"));
		scrollToEnd(driver, SearchBtn);
		click(driver, SearchBtn);
		waitInSeconds(driver, 5);	
		
		log.info("Policy Found");
		
		List<WebElement> polList, found = new ArrayList<WebElement>();
		
		boolean flag = true;
		int i = 1;
		WebElement FoundPolNo = null;		
		found = driver.findElements(By.xpath("//tr[@id='findpolicysummary[0]']"));
		log.info("Prior to while loop");
		
		while(flag)
		{	
			log.info("Entered into while loop");
			if(!found.isEmpty())
			{	
				polList = driver.findElements(By.xpath((String)FoundResult(i, false)));
				if(polList.isEmpty())
				{
					i = i+1;
					System.out.println("Current Quote is not in issued status");
					if(i>5)
					{
						break;
					}	
				}	
				else
				{	
					System.out.println("Issued policy found" + i); 
					FoundPolNo = (WebElement) FoundResult(i, true);
					try
					{
						scroll(driver, RowPerPage);
					}
					catch(Exception e)
					{
						System.out.println("No policy found for = "+ inputData.get("QuoteNum") );
					}
					waitToBeVisible(driver, FoundPolNo);
					click(driver, FoundPolNo);
					pageLoadWait(driver);
					flag = false;
				}
			}
		}												
	}		
}
