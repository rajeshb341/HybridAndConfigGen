package Pages;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.UtilClass;

public class BN100CoveragesPage extends UtilClass{
	WebDriver driver;
	public BN100CoveragesPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@name='DwellingCoverage']")
	WebElement covA;
	
	@FindBy(xpath="//input[@name='OtherStructureCoverage']")
	WebElement covB;
	
	@FindBy(xpath="//input[@name='PersonalPropertyCoverage']")
	WebElement covC;
	
	@FindBy(xpath="//input[@name='LossOfUseCoverage']")
	WebElement covD;
	
	@FindBy(xpath="//div[@id='WindDeductibleType']")
	WebElement WindDedType;
	
	@FindBy(xpath="//div[@id='AopPolicyDeductibleAmount']")
	WebElement aopDed;
	
	@FindBy(xpath="//div[@id='DeductiblePercentOrDollar']")
	WebElement perOrDol;
	
	@FindBy(xpath="//div[@id='DeductibleAmount']")
	WebElement dedAmt;
	
	@FindBy(xpath="//div[@id='DeductiblePercentage']")
	WebElement dedPer;
	
	@FindBy(xpath="//div[@id='WaterDamageDeductibleOption']")
	WebElement waterDamage;
	
	@FindBy(xpath = "//div[@id='PersonalLiabilityCoverageL']")
	WebElement covE;
	
	@FindBy(xpath = "//div[@id='MedicalPaymentsCoverageM']")
	WebElement covF;
	
	@FindBy(xpath = "//div[@id='PremiseLiability']")
	WebElement premLiab;
		
	@FindBy(xpath = "//div[@id='OrdinanceLawCoverage']")
	WebElement ordLaw;
	
	@FindBy(xpath = "//div[@id='VandalismOrMaliciousMischief']")
	WebElement vandalism;
	
	@FindBy(xpath = "//div[@id='WaterBackupDeductible']")
	WebElement waterBackup;
	
	@FindBy(xpath = "//div[@id='WaterDamageSublimit']")
	WebElement waterDamageSubLimit;
	
	@FindBy(xpath = "//div[@id='MoldCov']")
	WebElement moldCov;
	
	@FindBy(xpath = "//div[@id='TheftCoverage']")
	WebElement theftCov;
	
	@FindBy(xpath = "//div[@id='LossAssessment']")
	WebElement lossAssess;
	
	@FindBy(xpath = "//input[@name='Rate']")
	WebElement Rate;
	
	@FindBy(xpath = "//input[@name='TotalPropertyPremium']")
	WebElement PropPrem;
	
	@FindBy(xpath = "//input[@name='TotalLiabilityPremium']")
	WebElement LiabPrem;
	
    @FindBy(xpath="//button[@name='RefreshPremium']")
    WebElement refPrem;
    
    @FindBy(xpath="//button[@name='CreateQuote']")
    WebElement createQuote;
    
	@FindBy(xpath="//input[@name='StructureRentedtoOthers']")
	WebElement StructureRent;
	
	@FindBy(xpath="//input[@name='Description']")
	WebElement Description;
	
	@FindBy(xpath="//input[@name='BrokerageFee']")
	WebElement BrokerageFee;
	
	@FindBy(xpath="//input[@name='BrokerageFeeAdmitted']")
	WebElement BrokerageFeeAdmitted;
	
	@FindBy(xpath="//input[@name='BrokerageFeeDBPolicy']")
	WebElement BrokerageFeeDBPolicy;
	
	@FindBy(xpath="//input[@name='BrokerageFeeSplit']")
	WebElement BrokerageFeeSplit;
	
	@FindBy(xpath="//input[@name='InstallmentFee']")
	WebElement InstallmentFee;
	
	@FindBy(xpath="//input[@name='PLIGATax']")
	WebElement PLIGATax;
	
	@FindBy(xpath="//input[@name='ServicefeeMGA']")
	WebElement ServicefeeMGA;
	@FindBy(xpath="//input[@name='Servicefee']")
	WebElement Servicefee;
	
	@FindBy(xpath="//input[@name='CarrierInpsectionFee']")
	WebElement CarrierInpsectionFee;
	
	@FindBy(xpath="//input[@name='TaxAndRegulatoryFee']")
	WebElement TaxAndRegulatoryFee;
	
	@FindBy(xpath="//input[@name='MGACommissionPercentage']")
	WebElement mgaComm;

	@FindBy(xpath="(//button[@name='RefreshPremium'])[3]")
	WebElement refreshpremium;
	
	@FindBy(xpath="//button[@name='next']")
	WebElement nxtBtn;
	
	@FindBy(xpath="//span[text()='LIABILITY']")
	WebElement headerLiab;
	
	@FindBy(xpath="//span[text()='OPTIONAL COVERAGES']")
	WebElement optCov;
	
	@FindBy(xpath="//button[@name='CreateManuscript']")
	WebElement AddSubjBtn;
	
	public void updateCoverages(HashMap<String,String> inputData) {
		pageLoadWait(driver);
//		enterData(driver,covB,inputData.get("coverage_B"));
//		enterData(driver,covC,inputData.get("coverage_C"));
//		enterData(driver,covD,inputData.get("coverage_D"));
		
		scrollActions(driver,headerLiab);
//		loaderValidation(driver);
//		dropDownFunction(driver,WindDedType,inputData.get("WindDeductible_Type"));
//		loaderValidation(driver);
//		dropDownFunction(driver,aopDed,inputData.get("Aop_Deductible"));
//		loaderValidation(driver);
//		String perOrDollar = inputData.get("Deductible_Percent_or_Dollar");
//		dropDownFunction(driver,perOrDol,inputData.get("Deductible_Percent_or_Dollar"));
//		loaderValidation(driver);
//		if(perOrDollar.equals("Percent")) {
//			dropDownFunction(driver,dedPer,inputData.get("Deductible_Amount"));
//		}


        //Wind deductibale
	//	dropDownFunction(driver,dedAmt,inputData.get("Deductible_Amount"));

//		if(perOrDollar.equals("Dollar")) {
//			dropDownFunction(driver,dedAmt,inputData.get("Deductible_Amount"));
//		}
		//loaderValidation(driver);
//		dropDownFunction(driver,waterDamage,inputData.get("WaterDamage_Deductible"));
//		loaderValidation(driver);
//		
//		
//		scrollActions(driver,optCov);
//		dropDownFunction(driver,covE,inputData.get("Coverage_E"));
//		dropDownFunction(driver,covF,inputData.get("Coverage_F"));
//		dropDownFunction(driver,premLiab,inputData.get("Premises_Liability"));
//		
//		
//		dropDownFunction(driver,ordLaw,inputData.get("Ordinance_LawCoverage"));
//		dropDownFunction(driver,vandalism,inputData.get("Vandalism"));
//		dropDownFunction(driver,waterBackup,inputData.get("Water_Backup"));
//		dropDownFunction(driver,waterDamageSubLimit,inputData.get("WaterDamage_Sublimit"));
//		dropDownFunction(driver,moldCov,inputData.get("Mold_Cov"));
//		dropDownFunction(driver,theftCov,inputData.get("Theft_Coverage"));
//		dropDownFunction(driver,lossAssess,inputData.get("Loss_Assessment"));
		
		
		
		
		scrollActions(driver,LiabPrem);
		enterData(driver,Rate,inputData.get("RateValue"));
		enterData(driver,PropPrem,inputData.get("PropertyPremium"));
		enterData(driver,LiabPrem,inputData.get("LiabilityPremium"));
		/*
		 * enterData(driver,StructureRent,inputData.get("Structure_Rent"));
		 * enterData(driver,Description,inputData.get("Description"));
		 * enterData(driver,basePremium,inputData.get("Base_Premium"));
		 * enterData(driver,BrokerageFee,inputData.get("Brokerage_Fee"));
		 * enterData(driver,BrokerageFeeAdmitted,inputData.get("BrokerageFee_Admitted"))
		 * ;
		 * enterData(driver,BrokerageFeeDBPolicy,inputData.get("BrokerageFee_DBPolicy"))
		 * ; enterData(driver,BrokerageFeeSplit,inputData.get("BrokerageFee_Split"));
		 * enterData(driver,InstallmentFee,inputData.get("Installment_Fee"));
		 * enterData(driver,PLIGATax,inputData.get("PLIGA_Tax"));
		 * enterData(driver,ServicefeeMGA,inputData.get("Servicefee_MGA"));
		 * enterData(driver,Servicefee,inputData.get("Service_fee"));
		 * enterData(driver,CarrierInpsectionFee,inputData.get("CarrierInpsection_Fee"))
		 * ;
		 * enterData(driver,TaxAndRegulatoryFee,inputData.get("TaxAndRegulatory_Fee"));/
		 * /TaxAndRegulatoryFee
		 * enterData(driver,mgaComm,inputData.get("MGA_Commission"));
		 */
		scrollActions(driver,AddSubjBtn);
		click(driver,refreshpremium);
		pageLoadWait(driver);
		loaderValidation(driver);		
		
		scrollUp(driver,AddSubjBtn);
//		scrollActions(driver,AddSubjBtn);
		click(driver, createQuote);		
		pageLoadWait(driver);
	}
	
}
