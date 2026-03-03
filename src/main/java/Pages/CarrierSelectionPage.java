package Pages;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Pages.HomePage;

import Utils.UtilClass;

public class CarrierSelectionPage extends UtilClass{
	WebDriver driver;
	HomePage home = new HomePage(driver); 
	public CarrierSelectionPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@name='PolicyEffectiveDate']")
	WebElement effDate;
	
	@FindBy(xpath="//div[@id='TermInMonths']")
	WebElement term;
	
	@FindBy(xpath="//div[@id='BillingType']")
	WebElement billType;
	
	@FindBy(xpath="//div[@id='PolicyformOption']")
	WebElement lossSettlementType;
	
	@FindBy(xpath="//div[@id='QuoteType']")
	WebElement quoteType;
	
	@FindBy(xpath="//input[@id='LOB']")
	WebElement lob;
	
	@FindBy(xpath="//span[@class='MuiTouchRipple-root css-w0pj6f']")
	WebElement dropdown;
	
	@FindBy(xpath="//input[@id='CarrierName']")
	WebElement carrier;
	
	@FindBy(xpath="//button[@name='FindAvailableMarkets']")
	WebElement selBtn;
	
	@FindBy(xpath="//div[@class='MuiButtonBase-root MuiIconButton-root MuiExpansionPanelSummary-expandIcon jss301 MuiIconButton-edgeEnd']")
	WebElement subSummaryArrow;
	
	@FindBy(xpath="//div[@role='region']//div[@class='MuiGrid-root dynamicComponentAlignment MuiGrid-container MuiGrid-spacing-xs-3']")
	WebElement subSummary;
	
	@FindBy(xpath = "//a[@name='AddCoverages']")
	WebElement addCoveragesLink;	
	
	@FindBy(xpath="((//div[@id='root']//form[@id='child'])[3]//button)[1]")
	WebElement plusSymbol;
	
	@FindBy(xpath="(//div[@id='root']//form[@id='child'])[3]//input[@name='AdditionalCoverage']")
	WebElement addnlCoverage;
	
	@FindBy(xpath="(//div[@id='root']//form[@id='child'])[3]//input[@name='AdditionalCoverageLimits']")
	WebElement addnlLimit;
	
	@FindBy(xpath="(//button[@name='Save'])[1]")
	WebElement saveCoveragesBtn;
	
	@FindBy(xpath="//button[@name='Save']")
	WebElement saveBtn;
	
	@FindBy(xpath="//button[@name='nextButton']")
	WebElement createRFQBtn;
	
	@FindBy(xpath="//a[text()='Coverage Details']")
	WebElement CoverageDetailsLink;
	
	@FindBy(xpath="//input[@name='PolicyformOption']")
	WebElement policyForm;
	
	@FindBy(xpath="//a[@name='AdjustCoverages']")
	WebElement adjustCoverages;
	
	@FindBy(xpath="//input[@value='DP3']")
	WebElement dp3Policy;
	
	@FindBy(xpath="//input[@value='HO3']")
	WebElement ho3Policy;
	
	@FindBy(xpath="//input[@value='HO8']")
	WebElement ho8Policy;
	
	@FindBy(xpath="//input[@value='HO5']")
	WebElement ho5Policy;
	
	@FindBy(xpath="(//input[@name='ExcludeWind']/following::*[local-name()='svg'])[1]")
	WebElement exclWindHail;
	
	@FindBy(xpath="(//input[@name='DwellingCoverage'])[1]")
	WebElement covA;	
  
	@FindBy(xpath="//input[@placeholder='Verisk Replacement Cost Value']")
	WebElement VeriskCovA;
	
	@FindBy(id="CarrierDisplayName")
	WebElement CarSelectionDropDown;
	
	@FindBy(id="ContractName")
	WebElement ConSelectionDropDown;
	
	
	public void selectCarrier(HashMap<String,String> inputData) throws Exception {
		//selectDate(driver,effDate,inputData.get("Effective_Date"));
		pageLoadWait(driver);
		dropDownFunction(driver,term,inputData.get("Term"));
		dropDownFunction(driver,billType,inputData.get("Billing_Type"));
		dropDownFunction(driver,quoteType,inputData.get("Quote_Type"));
		dropDownFunction(driver,lossSettlementType,inputData.get("LossSettlement_Type"));
		
		Actions actions = new Actions(driver);
		
		covA.click();
		
		while (!covA.getAttribute("value").isEmpty()) 
		{
            actions.sendKeys(Keys.BACK_SPACE).perform();
        }
		
		String CovAValue = covA.getAttribute("value");
		if(CovAValue.contains(""))
		{
			enterData(driver,covA,inputData.get("coverage_A"));
		}	
		
		waitInSeconds(driver,2);
		if(inputData.get("OfficeName").equals("Houston")) 
		{
			String exclWind = inputData.get("Exclude_Wind_Hail");
			if(exclWind.equals("Yes")) {
				
				clickusingActions(driver,exclWindHail);
			}
		}
				
		scrollToEnd(driver,selBtn);
		click(driver,selBtn);	
		waitInSeconds(driver,5);
		
		String policyForm = inputData.get("Policy_Form");
		if(policyForm.equals("HO3")) {
			ho3Policy.click();
		}
		
		if(policyForm.equals("HO8")) {
			ho8Policy.click();
		}
		
		if(policyForm.equals("DP3")) 
		{
			dp3Policy.click();
		}
		
		if(policyForm.equals("HO5")) {
			ho5Policy.click();
		}
		
		loaderValidation(driver);
		waitInSeconds(driver,2);
		if(inputData.get("OfficeName").equals("Houston")) 
		{		
			dropDownFunction(driver, CarSelectionDropDown, inputData.get("CarrierName"));
			loaderValidation(driver);
			waitInSeconds(driver,2);
			dropDownFunction(driver, ConSelectionDropDown, inputData.get("ContractName"));
		}
		loaderValidation(driver);
		click(driver,adjustCoverages);	
		loaderValidation(driver);		
	}
}
