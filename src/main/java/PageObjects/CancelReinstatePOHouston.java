package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CancelReinstatePOHouston 
{
	WebDriver driver;
	
	public CancelReinstatePOHouston(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='app-body']//li[contains(@class,'open child_align')]//li//a[text()='Endorsement']")
	public WebElement EndoNavBar;
	
	@FindBy(xpath="//button[@name='AddEndorsement']")
	public WebElement AddEndoBtn;
	
	public WebElement EndoEffDate(int i)
	{
		String xpath = "((//tr[contains(@class,'FocusAnchor_endorsementlist_dataList')])["+i+"]//td)[3]";
		return driver.findElement(By.xpath(xpath));
	}
	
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
	
	@FindBy(xpath="//input[@name='OverridenCancelPremium']")
	public WebElement BasePremiumInput;
	
	@FindBy(xpath="//footer")
	public WebElement FooterXpath;
	
	@FindBy(xpath="//input[@name='MinimumEarnedPremium']")
	public WebElement MEPInput;
	
	@FindBy(xpath="//h6//*[text()='Cancel Summary']")
	public WebElement CancelSummaryText;
	
	@FindBy(xpath="//h6//*[text()='Reinstate Summary']")
	public WebElement ReiSummaryText;
	
	public WebElement NoOfEndo(WebDriver driver, int i) 
	{
        String xpath = "((//tr[contains(@class,'FocusAnchor_endorsementlist_dataList')]//td)[1]//p)["+i+"]";               
        return driver.findElement(By.xpath(xpath));
    }
	
}
