package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EndorsementPO 
{

	WebDriver driver;
	
	public EndorsementPO(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public WebElement NoOfEndo(int i)
	{
		String xpath = "((//tr[contains(@class,'FocusAnchor_ncendorsementlist_dataList')]//td)[1]//p)["+i+"]";
		return driver.findElement(By.xpath(xpath));
	}
	
	@FindBy(xpath="//div[@class='app-body']//li[contains(@class,'open child_align')]//li//a[text()='Endorsement']")
	public WebElement EndoNavBar;
	
	@FindBy(xpath="//button[@name='AddEndorsement']")
	public WebElement AddEndoBtn;
		
	@FindBy(name = "SaveEndorsementEffectiveDate")
    public WebElement EndoSaveBtn;
	
	@FindBy(name = "Proceed")
    public WebElement EndoProceedBtn;
	
	@FindBy(id = "EndorsementEffectiveDate")
    public WebElement EndoEffDateInput;
		
	@FindBy(xpath = "((//ul[@class='nav-dropdown-items'])[2]//li)[2]//a")
    public WebElement EndoInsDetail;
	
	@FindBy(xpath = "//*[@name='next']")
    public WebElement EndoInsSaveNxt;

	@FindBy(xpath = "(//*[@name='next'])[2]")
    public WebElement EndoCsPageBtn;
	
	@FindBy(xpath = "(//div[@aria-haspopup='listbox' and text()='5'])[2]")
    public WebElement RowExtendDiv;
	
	@FindBy(xpath = "//div[@class='app-body']//div[contains(@class,'PolicyInformationHeader__wrapperClass')]//label[@id='PolicyEffectiveDate_label']/following-sibling::p")
    public WebElement PolEffDate;
		
	@FindBy(xpath = "//div[@class='app-body']//div[contains(@class,'PolicyInformationHeader__wrapperClass')]//label[@id='PolicyExpirationDate_label']/following-sibling::p")
    public WebElement PolExpDate;
	
	@FindBy(xpath = "//h6[text()='Insured Details']")
    public WebElement InsDetailsText;
		
	@FindBy(xpath = "//div[@id='EndorsementReason']")
    public WebElement EndorsementType;
	
	@FindBy(xpath = "//*[@name='CarrierEndorsementNumber']")
    public WebElement CarEndoInput;
	
	@FindBy(xpath = "//a[@name='ReviewEndorsementChanges']")
    public WebElement ReviewEndoBtn;
	
	@FindBy(xpath = "//button[@name='LooksGood']")
    public WebElement LooksGoodBtn;
	
	@FindBy(xpath = "//button[@name='IssueEndorsement']")
    public WebElement IssueEndorsementBtn;
	
	@FindBy(xpath="//*[text()='Policy List']")
	public WebElement PolLstTxt;
	
	@FindBy(xpath = "//h6[text()='Documents']")
	public WebElement EndoDocSection;
		
	@FindBy(xpath = "//div[contains(@class,'AdjustCoverageBgColor')]//h6//span[text()='PROPERTY']")
	public WebElement CSPagePropText;
	
	@FindBy(xpath = "//*[@id='ValidationEndorsement_label']")
	public WebElement EndoSubjValdation;
	
	@FindBy(xpath = "//a[@name= 'Subjectivityendorsement']")
	public WebElement GoToSubjBtn;
	
	@FindBy(xpath = "(((//div[@class='relative-container-wrapper']//form//div[contains(@class,'SubjectivityList__wrapperClass')]//div[@id='subjectivitylist__dragIdentifier']//tr)[1]//th)[1]//span)[2]")
	public WebElement SubjCheckBox;
	
	@FindBy(xpath = "//div[@class='app-body']//form//*[@id='action']")
	public WebElement SubjStatusDropDown;
	
	@FindBy(xpath = "(//ul)[5]//li//a[text()='Endorsement Summary']")
	public WebElement EndoSummary;
		
	@FindBy(xpath = "//button[@name='Confirm']")
	public WebElement SubjConfirmBtn;
	
    public Object EndoQuoteNumClick(boolean flagvalue, int i)
    {
    	String InProgressEndo = "((//td//p[text()='In Progress'])["+i+"]//ancestor::td//preceding-sibling::td)[2]//a";
    	
    	if(flagvalue)
    	{	
    		return InProgressEndo;
    	}
    	else
    	{
    	    return driver.findElement(By.xpath(InProgressEndo));
    	}	
    }    
    
    public WebElement IssuedEffDate(int i)
    {
    	String xpath = "((//div[contains(@class,'elevation5 MuiPaper-rounded')]//table[@aria-label='collapsible table']//tr//td//p[text()='Issued'])["+i+"]//ancestor::td//preceding-sibling::td)[3]";
    	return driver.findElement(By.xpath(xpath));
    }
    
    public WebElement MonetoryRadioBtn(String value)
    {
    	String xpath = "//input[@name='Monetary' and @value = '"+value+"']";
    	return driver.findElement(By.xpath(xpath));
    }
}