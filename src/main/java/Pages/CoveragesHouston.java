package Pages;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Utils.ExcelOperations;
import Utils.UtilClass;

public class CoveragesHouston extends UtilClass{
	WebDriver driver;
	public CoveragesHouston(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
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
	
	@FindBy(xpath="//input[@name='WaterDamageDeductibleOption']")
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
	
	@FindBy(xpath = "//input[@name='BasePremium']")
	WebElement basePrem;
	
    @FindBy(xpath="//button[@name='RefreshPremium']")
    WebElement refPrem;
    
    @FindBy(xpath="//button[@name='CreateQuote']")
    WebElement createQuote;
    
	@FindBy(xpath="//input[@name='StructureRentedtoOthers']")
	WebElement StructureRent;
	
	@FindBy(xpath="//input[@name='Description']")
	WebElement Description;
	
	@FindBy(xpath="//input[@name='BasePremium']")
	WebElement basePremium;
	
	@FindBy(xpath="//button[@name='Save']")
	WebElement rateAndSave;
	
	@FindBy(xpath="//button[@name='next']")
	WebElement nxtBtn;
	
	@FindBy(xpath="//span[text()='LIABILITY']")
	WebElement headerLiab;
	
	@FindBy(xpath="//span[text()='OPTIONAL COVERAGES']")
	WebElement optCov;		
	
	@FindBy(xpath="//div[@id='Personalinjury']")
	WebElement perInjury;
	
	@FindBy(xpath="//p[text()='Water Damage Sublimit']")
	WebElement optCovLabel1;
	
	@FindBy(xpath="//div[@id='ExtendedReplacementCost']")
	WebElement ERC;
	
	@FindBy(xpath="//div[@id='IdentityFraudCoverageYN']")
	WebElement idFraud;
	
	@FindBy(xpath="//div[@id='GolfCartPhysicalDamageCoverage']")
	WebElement golfCart;
	
	@FindBy(xpath="//label[text()='Mortgage Replacement Expense']")
	WebElement optCovLabel2;
	
	@FindBy(xpath="//div[@id='InflationGuardCoverage']")
	WebElement inflationGuard;
	
	@FindBy(xpath="//div[@id='BusinessProperty']")
	WebElement busiProp;
	
	@FindBy(xpath="//div[@id='SpecialCoverageC']")
	WebElement splCovC;
	
	@FindBy(xpath="//div[@id='LockReplacement']")
	WebElement lockReplacement;
	
	@FindBy(xpath="//div[@id='ServiceLineCoverageYN']")
	WebElement serviceLine;
	
	@FindBy(xpath="//div[@id='Pollution']")
	WebElement pollution;
	
	@FindBy(xpath="//div[@id='RecreationalMotorVehicleLiabilityCoverage']")
	WebElement recreation;
	
	@FindBy(xpath="//div[@id='MortgageReplacementExpense']")
	WebElement mortgageeReplacement;
	
	@FindBy(xpath="//label[text()='Coc/renovation endorsement']")
	WebElement optCovLabel3;
	
	@FindBy(xpath="//div[@id='ExtendedLiabilityCoverage']")
	WebElement extendedLiab;
	
	@FindBy(xpath="//div[@id='CatastrophicGroundCollapse']")
	WebElement catastrophe;
	
	@FindBy(xpath="//div[@id='MechanicalBreakdown']")
	WebElement mechanical;
	
	@FindBy(xpath="//input[@name='WindSublimit']")
	WebElement windSubLimit;
	
	@FindBy(xpath="//div[@id='PersonalPropertyReplacementcost']")
	WebElement personalProp;
	
	@FindBy(xpath="//div[@id='AopDeductibleWaiver']")
	WebElement AOPWaiver;
	
	@FindBy(xpath="//div[@id='RoofExclusion']")
	WebElement roofExclusion;
	
	@FindBy(xpath="//div[@id='CocRenovationEndorsement']")
	WebElement coc;
	
	@FindBy(xpath="//div[@id='PremisesLiabilityRestriction']")
	WebElement premisesLiabRestriction;
	
	@FindBy(xpath="//div[@id='CyberCoverage']")
	WebElement cyber;
	
	@FindBy(xpath="//div[@id='ManagementCompanyCoverage']")
	WebElement management;

	@FindBy(xpath="(//button[@name='RefreshPremium'])[3]")
	WebElement refreshpremium;
	
	@FindBy(xpath="//button[@name='CreateManuscript']")
	WebElement AddSubjBtn;
	
	@FindBy(xpath="//label[text()='Quote Number -']//following-sibling::p")
	WebElement GetQuoteNum;
	
	public void updateCoverages(HashMap<String,String> inputData) throws IOException {
	
		loaderValidation(driver);
		//enterData(driver,covB,inputData.get("coverage_B"));
		//enterData(driver,covC,inputData.get("coverage_C"));
		//enterData(driver,covD,inputData.get("coverage_D"));
		
		scrollActions(driver,headerLiab);
		loaderValidation(driver);
		String exclWind = inputData.get("Exclude_Wind_Hail");
//		if(exclWind.equals("No")) {
//		dropDownFunction(driver,WindDedType,inputData.get("WindDeductible_Type"));
//		loaderValidation(driver);
//		}
//		
		dropDownFunction(driver,aopDed,inputData.get("Aop_Deductible"));
		loaderValidation(driver);
		
		if(exclWind.equals("No")) 
		{
			dropDownFunction(driver,dedPer,inputData.get("Deductible_Amount"));
			loaderValidation(driver);
		}
		
		/*
		dropDownFunction(driver,ordLaw,inputData.get("Ordinance_LawCoverage"));
		dropDownFunction(driver,ERC,inputData.get("Houston_ERC"));
		dropDownFunction(driver,waterBackup,inputData.get("Water_Backup"));
		*/
		scrollActions(driver,inflationGuard);
		dropDownFunction(driver,lossAssess,inputData.get("Loss_Assessment"));
		
		pageLoadWait(driver);
		
		scrollActions(driver,roofExclusion);
		dropDownFunction(driver,AOPWaiver,inputData.get("Houston_AOPWaiver"));
		
		waitInSeconds(driver, 3);
		scrollActions(driver, AddSubjBtn);		
		click(driver,refreshpremium);
		
		pageLoadWait(driver);	
			
		scrollUp(driver, AddSubjBtn);
		try
		{
			click(driver,createQuote);
		}
		catch(Exception e)
		{
			scroll(driver, createQuote);
			click(driver,createQuote);
		}
	
		pageLoadWait(driver);
//		try {
//		loaderValidation(driver);
//		scrollActions(driver,covE);
//		dropDownFunction(driver,waterDamage,inputData.get("WaterDamage_Deductible"));
//		loaderValidation(driver);
//				
//		scrollActions(driver,optCov);
//		dropDownFunction(driver,covE,inputData.get("Coverage_E"));
//		dropDownFunction(driver,covF,inputData.get("Coverage_F"));
//		dropDownFunction(driver,perInjury,inputData.get("Houston_Personal_Injury"));
//		
//		scrollActions(driver,optCovLabel1);
//		
//		
//		
//		dropDownFunction(driver,moldCov,inputData.get("Mold_Cov"));
//		dropDownFunction(driver,idFraud,inputData.get("Houston_IdentityFraud"));
		
//		dropDownFunction(driver,golfCart,inputData.get("HoustonGolfCart"));		
//		
//		scrollActions(driver,optCovLabel2);
//		dropDownFunction(driver,inflationGuard,inputData.get("Houston_InflationGuard"));
//		dropDownFunction(driver,busiProp,inputData.get("Houston_Business_Property"));
//		dropDownFunction(driver,splCovC,inputData.get("Houston_SpecialCoverage_C"));
//		dropDownFunction(driver,lockReplacement,inputData.get("Houston_LockReplacement"));
//		dropDownFunction(driver,serviceLine,inputData.get("Houston_Serviceline"));
//		dropDownFunction(driver,pollution,inputData.get("Houston_Pollution"));
//		dropDownFunction(driver,recreation,inputData.get("Houston_RecreationalVehicle"));
//		dropDownFunction(driver,mechanical,inputData.get("Houston_Mechnical_BreakDown"));
//		
//		scrollActions(driver,optCovLabel3);
//		dropDownFunction(driver,mortgageeReplacement,inputData.get("Houston_Mortgagee_Replacement"));
//		dropDownFunction(driver,extendedLiab,inputData.get("Houston_Extended_Liability"));
//		dropDownFunction(driver,catastrophe,inputData.get("Houston_Catastrophe"));
//		}
//		catch(Exception e)
//		{
//			e.printStackTrace();
//		}
		
//		if(exclWind.equals("No")) {
//		enterData(driver,windSubLimit,inputData.get("Houston_WindSublimit"));	
//		}
//		dropDownFunction(driver,personalProp,inputData.get("Houston_PersonalPropertyReplacementCost"));
		
//		dropDownFunction(driver,roofExclusion,inputData.get("Houston_RoofExclusion"));
//		
//		scrollActions(driver,refreshpremium);
//		dropDownFunction(driver,coc,inputData.get("Houston_COC"));
//		dropDownFunction(driver,coc,inputData.get("Houston_Premises_Restriction"));
//		dropDownFunction(driver,cyber,inputData.get("Houston_Cyber"));
//		dropDownFunction(driver,management,inputData.get("Houston_Management"));
						
	}	
}
