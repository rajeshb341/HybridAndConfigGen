package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SubjecivityQuotePO 
{

	WebDriver driver;
	public SubjecivityQuotePO(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="(//div[@class='app-body']//ul)[1]//li[contains(@class, 'open child_align')]//a[text()='Subjectivities']")
	public WebElement SubjectivitiesToggle;
	
	@FindBy(xpath="//*[text()='Rows per page:']//following::div[@aria-haspopup='listbox']")
	public WebElement RowDropDown;
	
	@FindBy(xpath="//li[@data-value='15']")
	public WebElement DropDownNo;
	
	@FindBy(xpath="//*[text()='Rows per page:']//following::p")
	public WebElement NoOfSubj;
	
	@FindBy(xpath="//button[@aria-label = 'Next page']")
	public WebElement SubjNxtPage;
		
	public WebElement SubjStatus(WebDriver driver, String status) 
	{
        String xpath = "//li[@data-value='" + status + "']";
        
        return driver.findElement(By.xpath(xpath));
    }
	
	@FindBy(xpath="((//div[@class='app-body']//ul)[1]//li[contains(@class, 'open')]//li)[1]")
	public WebElement QuoteDetailsPage;
	
	@FindBy(xpath="//h6[text()='Subjectivity List']")
	public WebElement SubjListWording;

    @FindBy(xpath="//button[@type='button' and contains(text(),'Quote Proposal')]")
    public WebElement QuoteProposalUrl;

    @FindBy(xpath="//*[text()='Sent To']")
    public WebElement EmailTag;


}
