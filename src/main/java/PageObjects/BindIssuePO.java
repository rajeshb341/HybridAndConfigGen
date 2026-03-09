package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BindIssuePO 
{

	WebDriver driver;
	
	public BindIssuePO(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//button[@name='BindRequest']")
	public WebElement BindRequestBtn;
	
	@FindBy(xpath="//button[@name='IssueBinder']")
	public WebElement IssueBinderBtn;
	
	@FindBy(xpath="//input[@name='PolicyNumber']")
	public WebElement PolicyNoInput;
	
	@FindBy(xpath="//div[@id = 'InspectionType']")
	public WebElement InsDropDown;
	
	@FindBy(xpath="//button[@name = 'IssueBinder']")
	public WebElement CreateBindCoverLetter;
		
	@FindBy(xpath="//label[text()='Policy Number -']//following-sibling::p")
	public WebElement PolNoHeader;
	
	@FindBy(xpath="//input[@aria-label='secondary checkbox']")
	public WebElement ClearanceCheckBox;
	
	@FindBy(xpath="//input[@name='PrincipalFirstName']")
	public WebElement ContactFname;
	
	@FindBy(xpath="//input[@name='PrincipalLastName']")
	public WebElement ContactLname;	
	
	@FindBy(xpath="//button[@name='Save']")
	public WebElement PBoundChkListSave;
	
	@FindBy(xpath="//button[@name='IssuePolicy']")
	public WebElement IssuePolBtn;
	
	@FindBy(xpath="//h6[text()='Documents']")
	public WebElement DocText;
	
	@FindBy(id="ContractName")
	public WebElement ContractSelection;

    @FindBy(xpath="//*[text()='Sent To']")
    public WebElement EmailTag;

    @FindBy(xpath="//*[text()='Policy List']")
    public WebElement PolTxt;
	
}
