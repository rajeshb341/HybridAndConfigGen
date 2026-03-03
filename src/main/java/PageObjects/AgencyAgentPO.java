package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AgencyAgentPO 
{
	WebDriver driver;

	 public AgencyAgentPO(WebDriver driver) {
  	   this.driver = driver;
  	   PageFactory.initElements(driver, this);
     }
	
	 @FindBy(xpath = "(//button[@name='HomeOwners'])[2]")  
	    public WebElement quoteNow;
	       
	    @FindBy(xpath="//button[@name='Change']")
	    public WebElement changeBtn;
	   	
	   	@FindBy(xpath="(//form[@id='child'])[2]//input[@name='EntitledOffice']")
	   	public WebElement officeBtn;
	   	
	   	@FindBy(xpath="//input[@name='AssignedUnderwriter']")
	   	public WebElement underwriterdropdown;
	   	
	   	@FindBy(xpath="//button[@name='Update']")
	   	public WebElement updateBtn;
	   	
	   	@FindBy(xpath="//*[name()='svg' and @class='MuiSvgIcon-root MuiSelect-icon']")
	   	public WebElement svg;
	   	
	    @FindBy(id="AgencyAgentLookUpValue")
	    public WebElement AgencyIp;
	       
	    @FindBy(xpath="//button[@type='submit']")
	    public WebElement nextBtn;
	    
	    @FindBy(xpath="//input[@placeholder='Enter Insured Mailing Address *']")
		public WebElement insAddr;
	    
	    @FindBy(xpath="//div[@id='Type']")
		public WebElement insType;
		
		@FindBy(xpath="//input[@placeholder='Name of LLC/LLP/Corporation? *']")
		public WebElement insFname;
		
		@FindBy(xpath="//input[@placeholder='First Name *']")
		public WebElement indvidualFname;
		
		@FindBy(xpath="//input[@placeholder='Last Name *']")
		public WebElement insLname;
		
		@FindBy(xpath="//input[@placeholder='Name of Trust/Estate? *']")
		public WebElement trusteeFname;
		
		@FindBy(xpath="//input[@name='InspectionContactFirstName']")
		public WebElement phNo;
	    
		@FindBy(xpath="//input[@id='Dob']")
		public WebElement dob;
		
		@FindBy(xpath="//input[@name='StreetNumberAddress1']")
		public WebElement address;
	    
		@FindBy(xpath="//input[@name='StreetNumberAddress1']")
		public WebElement insAddLine1;
		
	    public WebElement AddOrFindIns(String i)
	    {
	    	WebElement InsSelection = driver.findElement(By.xpath("//input[@type='radio' and @value='"+i+"']"));	    	
	    	//Add New Insured
	    	return InsSelection;
	    }
	 
}
