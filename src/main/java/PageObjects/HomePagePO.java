package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePagePO 
{

	WebDriver driver;
	public HomePagePO(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Home']")
	public WebElement homeBtn;
	
	@FindBy(xpath="//button[@name='Change']")
	public WebElement changeBtn;
	
	@FindBy(name="password")
	public WebElement Password;

	@FindBy(xpath="//input[@name='EntitledOffice']")
	public WebElement officeBtn;
	
	@FindBy(xpath="//input[@name='AssignedUnderwriter']")
	public WebElement underwriterdropdown;
	
	@FindBy(xpath="//button[@name='Update']")
	public WebElement updateBtn;
	
	@FindBy(xpath="//*[name()='svg' and @class='MuiSvgIcon-root MuiSelect-icon']")
	public WebElement svg;

}
