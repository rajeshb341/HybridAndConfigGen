package Pages;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Pages.HomePage;

import Utils.UtilClass;

public class InsuredDetails extends UtilClass{
	
	
	WebDriver driver;
	HomePage home = new HomePage(driver);
	public InsuredDetails(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//*[contains(@class,'InsuredSearchBrokerageMarkets__wrapperClass')]//input[@value='HybridConfigured']")
	WebElement HybridMarketRB;
	
	@FindBy(xpath="//*[contains(@class,'InsuredSearchBrokerageMarkets__wrapperClass')]//input[@value='Configured']")
	WebElement configuredMarketRB;
	
	@FindBy(xpath="//input[@name='StreetNumberAddress1']")
	WebElement address;
	
	@FindBy(xpath="//div[@id='Type']")
	WebElement insType;
	
	@FindBy(xpath="//input[@name='FirstName1']")
	WebElement insFname;
	
	@FindBy(xpath="//input[@name='LastName2']")
	WebElement insLname;
	
	@FindBy(xpath="//input[@placeholder='Enter Insured Mailing Address *']")
	WebElement insAddr;
		
	@FindBy(xpath="//button[@name='nextButton']")
	WebElement nxtBtn;
	
	@FindBy(xpath = "//div[@class='MuiButtonBase-root MuiIconButton-root MuiExpansionPanelSummary-expandIcon jss1049 MuiIconButton-edgeEnd']//span[@class='MuiIconButton-label']")
	WebElement subSummary;
	
	@FindBy(xpath="//label[@id='SubmissionNumber_label']/following::p")
	WebElement subNo;
	
	@FindBy(xpath="(//button[@class='MuiButtonBase-root MuiIconButton-root'])[3]")
	WebElement calenderBtn;
	
	@FindBy(xpath="//p[@class='MuiTypography-root MuiTypography-body2 MuiTypography-colorInherit' and text()=6]")
	WebElement date;
	
	@FindBy(xpath="//span[text()='OK']")
	WebElement okBtn;
	
	@FindBy(xpath="//input[@name='PhoneNumber']")
	WebElement phNo;
	
	@FindBy(xpath="//input[@id='Dob']")
	WebElement dob;
	
	@FindBy(xpath="//input[@name='PrincipalFirstName']")
	WebElement PrincipleFname;
		
	@FindBy(xpath="//input[@name='PrincipalLastName']")
	WebElement PrincipleLname;
	
	@FindBy(xpath="//div[@id='LLCLLPCorporationBusinessActivity']")
	WebElement LLCBsnsAcvty;
	
	@FindBy(xpath="//li[@data-value='No']")
	WebElement BsnsAcvty;
	
	@FindBy(xpath="//input[@name='TrusteeFirstName']")
	WebElement TrusteeFname;
	
	@FindBy(xpath="//input[@name='TrusteeLastName']")
	WebElement TrusteeLname;
	
	@FindBy(xpath="//input[@name='Grantors']")
	WebElement Grantor;
	
	public void fillInsuredDetails(HashMap<String,String> inputData) 
	{

		loaderValidation(driver);
		if(home.offName.equals("Houston")) 
		{
			configuredMarketRB.click();
		}
		else 
		{
			HybridMarketRB.click();
		}
		
		dropDownFunction(driver,insType,inputData.get("Insured_Type"));
	    String ins_type = inputData.get("Insured_Type");
	       
	    if(ins_type.equals("Individual")) 
	    {
	    	 enterData(driver, insFname, inputData.get("Insured_FirstName"));
             enterData(driver, insLname, inputData.get("Insured_LastName"));
             enterData(driver, dob, inputData.get("Date_Of_Birth"));
             //enterData(driver,phNo,inputData.get("Phone_Number"));
             enterPhoneNumber(driver,phNo,inputData.get("Phone_Number"));
             selectAddress(driver,insAddr,inputData.get("Insured_Address"),address);             
	    }
	    
	    if(ins_type.equals("LLC/LLP/Corporation")) 
	    {
	    	 enterData(driver, insFname, inputData.get("LLC_FirstName"));
	    	 enterData(driver, PrincipleFname, inputData.get("Insured_FirstName"));
	    	 enterData(driver, PrincipleLname, inputData.get("Insured_LastName"));
	    	 scrollActions(driver, insAddr);
	    	 waitToBeVisible(driver, LLCBsnsAcvty);
	    	 click(driver, LLCBsnsAcvty);
		     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    	 wait.until(ExpectedConditions.elementToBeClickable((BsnsAcvty)));
	    	 BsnsAcvty.click();
	    	 enterData(driver,phNo,inputData.get("Phone_Number"));
	    	 selectAddress(driver,insAddr,inputData.get("Insured_Address"),address);
	    }
	    
	    if(ins_type.equals("Trust/Estate")) 
	    {
	    	enterData(driver, insFname, inputData.get("Trust_Name"));
	    	enterData(driver, TrusteeFname, inputData.get("Insured_FirstName"));
	    	enterData(driver, TrusteeLname, inputData.get("Insured_LastName"));
	    	enterData(driver, Grantor, inputData.get("LLC_FirstName"));
	    	selectAddress(driver,insAddr,inputData.get("Insured_Address"),address);
	    } 
	   
	    scrollToEnd(driver,nxtBtn);
	    click(driver,nxtBtn);	
	}
}

