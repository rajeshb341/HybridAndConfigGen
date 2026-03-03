package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CancelReinstateBN100PO 
{

	WebDriver driver;
	
	public WebElement NoOfEndo(WebDriver driver, int i) 
	{
        String xpath = "((//tr[contains(@class,'FocusAnchor_endorsementlist_dataList')]//td)[1]//p)["+i+"]";               
        return driver.findElement(By.xpath(xpath));
    }
	
	public CancelReinstateBN100PO(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='app-body']//li[contains(@class,'open child_align')]//li//a[text()='Endorsement']")
	public WebElement EndoNavBar;
	
	@FindBy(xpath="//button[@name='AddEndorsement']")
	public WebElement AddEndoBtn;
	
	public Object EndoEffDate(boolean returnType,int i)
	{
		String xpath = "((//tr[contains(@class,'FocusAnchor_endorsementlist_dataList')])["+i+"]//following::td[2]//p[text()='Issued']/ancestor::td/preceding-sibling::td)[3]";

		if(returnType)
		{	
			return xpath;
		}
		else
		{
			return driver.findElement(By.xpath(xpath));
		}	
	}
	
	@FindBy(xpath="(//div[@aria-haspopup='listbox' and text()='5'])[2]")
	public WebElement RowDropDown;
	
	@FindBy(xpath="//li[@data-value='25']")
	public WebElement DropDownNo;
	
	@FindBy(xpath="//div[@class='app-body']//li[contains(@class,'open child_align')]//li//a[text()='Cancel/Reinstate']")
	public WebElement CancelNavBar;
	
	@FindBy(xpath="//button[@name='Proceed']")
	public WebElement CancelProceedBtn;
	
	@FindBy(xpath="//*[@id='PolicyEffectiveDate_label']//following-sibling::p")
	public WebElement PolEffDate;
	
	@FindBy(xpath="//*[@id='PolicyExpirationDate_label']//following-sibling::p")
	public WebElement PolExpDate;
	
	@FindBy(xpath="//div[@id='CancellationType']")
	public WebElement CancelType;
	
	@FindBy(xpath="//div[@id='CancellationReason']")
	public WebElement CancelReason;
		
	@FindBy(xpath="//input[@name='Rate']")
	public WebElement CancelRateInput;


    @FindBy(xpath = "//input[@name='ReturnPropertyPremium']")
    public  WebElement ReturnPropertyPremium;
	
	@FindBy(xpath="//input[@id='CancellationDate']")
	public WebElement CancelEffDate;
	
	@FindBy(xpath="//button[@name='ISSUECANCELLATION']")
	public WebElement IssueCanceBtn;
	
	@FindBy(xpath="//div[@class='app-body']//li[contains(@class,'open child_align')]//li//a[text()='Renewal']")
	public WebElement RenewalNavBar;
	
	@FindBy(xpath="//button[@name='REQUESTREINSTATE']")
	public WebElement ReqReiBtn;
	
	@FindBy(xpath="//div[@id='ReinstateReason']")
	public WebElement ReiReason;
	
	@FindBy(xpath="//button[@name='REINSTATEPOLICY']")
	public WebElement ReiPolBtn;
	
	@FindBy(xpath="//div[contains(@class,'totalPremiumStyling')]")
	public WebElement PremiumHeader;
	
	@FindBy(xpath="//div[contains(@class,'Grid_premiumoverlay')]//p")
	public WebElement BasePremiumElement;
		
	@FindBy(xpath= "//input[@name='ReturnPropertyPremium']")
	public WebElement PropPremiumInput;
	
	@FindBy(xpath="//input[@name='ReturnLiabilityPremium']")
	public WebElement LiabPremiumInput;
	
	@FindBy(xpath="//footer")
	public WebElement FooterXpath;
	
	@FindBy(xpath="//input[@name='MinimumEarnedPremium']")
	public WebElement MEPInput;
	
	@FindBy(xpath="//h6//*[text()='Cancel Summary']")
	public WebElement CancelSummaryText;
	
	@FindBy(xpath="//h6//*[text()='Reinstate Summary']")
	public WebElement ReiSummaryText;
	
}
