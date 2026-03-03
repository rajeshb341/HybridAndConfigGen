package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InsuredPO 
{
	WebDriver driver;

	public InsuredPO(WebDriver driver)
	{		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@value='Configured']")
	public WebElement ConfigMarketRB;
	
	
	@FindBy(xpath="//input[@value='HybridConfigured']")
	public WebElement HybridgMarketRB;
	
	@FindBy(xpath="//input[@placeholder='Enter Risk Address *']")
	public WebElement LocationAddress;

	@FindBy(xpath="//input[@name='InspectionContactFirstName']")
	public WebElement phNo;
	
	@FindBy(xpath="(//*[@id='MailingAddressUsedForAtleastSixMonths'])[2]")
	public WebElement MailingAddressYesOrNo;
	
	@FindBy(id="MailingAddressUsedForAtleastSixMonths")
	public WebElement MailingAddressYesOrNoOption;
	
	@FindBy(name="InsuredsPreviousMailingAddress")
	public WebElement InsPrevMailAddress;
	
	@FindBy(id="LOB")
	public WebElement LOB;
		
	@FindBy(xpath="//button[@name='nextButton']")
	public WebElement InsTileNextBtn;
	
	@FindBy(xpath="(//input[@name='StreetNameAddress2'])[2]")
	public WebElement AddLine2;
	
	public WebElement MailingAddressSuggestion(String YesOrNo)
	{
		WebElement ele = driver.findElement(By.xpath("//li[@data-value='"+YesOrNo+"']"));
		return ele;
	}
}
