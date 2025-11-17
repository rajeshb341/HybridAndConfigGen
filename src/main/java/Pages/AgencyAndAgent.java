package Pages;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.UtilClass;

public class AgencyAndAgent extends UtilClass {
       WebDriver driver;
       public AgencyAndAgent(WebDriver driver) {
    	   this.driver = driver;
    	   PageFactory.initElements(driver, this);
       }
       
       
       @FindBy(xpath = "//span[text()='Quote Now']")  
       WebElement quoteNow;
       
     @FindBy(xpath="//button[@name='Change']")
   	WebElement changeBtn;
   	
   	@FindBy(xpath="(//form[@id='child'])[2]//input[@name='EntitledOffice']")
   	WebElement officeBtn;
   	
   	@FindBy(xpath="//input[@name='AssignedUnderwriter']")
   	WebElement underwriterdropdown;
   	
   	@FindBy(xpath="//button[@name='Update']")
   	WebElement updateBtn;
   	
   	@FindBy(xpath="//*[name()='svg' and @class='MuiSvgIcon-root MuiSelect-icon']")
   	WebElement svg;
     
       @FindBy(id="AgencyAgentLookUpValue")
       WebElement AgencyIp;
       
       @FindBy(xpath="//button[@type='submit']")
       WebElement nextBtn;
       
       public void fillAgency(HashMap<String,String> inputData) 
       {  	
    	   click(driver,quoteNow);
    	   agencySelect(driver,AgencyIp,inputData.get("Agency_name"));
    	   scrollToEnd(driver,nextBtn);
    	   click(driver,nextBtn);   	  
       }
       
}
