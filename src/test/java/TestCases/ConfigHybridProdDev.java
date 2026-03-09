package TestCases;

import java.io.IOException;
import java.util.HashMap;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import Base.BaseClass;
import Pages.*;
import PageObjects.*;
import Utils.*;


@Listeners(CustomListener.class)

public class ConfigHybridProdDev {
     WebDriver driver;
     BaseClass base;
     LoginPage login;
     HomePage home;
     AgencyAndAgent agency;
     InsuredDetails insured; 
     LocationDetails location;
     CarrierSelectionPage carrier;
     BN100CoveragesPage coverage;
     CoveragesHouston covHouston;
     QuoteSummaryPage quote;
     IssuePolicy policy;
     SubjecivityQuotePO SubjPO;
     SubjectivityQuote SubjQuote;
     BindIssuePO BindPO;
     BindIssue BindIssue;
     FindPolicy Fpolicy;
     CancelAndReinstateBN100 CancelRei;
     EndorsementPO EndoPO;
     Endorsement Endo;
     CancelAndReinstateHouston CancelHouston;
     CancelReinstateBN100PO CancelBN100PO;
     CancelReinstatePOHouston CancelHoustonPO;
     AgencyAgentPO agencyPO;
     InsuredPO InsPO;
     HomePagePO HomePO;
     
     
     @BeforeTest
     public void openBrowser() throws IOException, InterruptedException 
     {
    	 base = new BaseClass();
    	 driver = base.browserLaunching();	
    	 login = new LoginPage(driver);
    	 login.getCredentials();   	    	  
     }
     
     @Test(dataProvider = "RTConnector", dataProviderClass = ExcelOperations.class)
     public void endToEndTesting(HashMap<String,String> inputData) throws Exception {
//    	 try
//    	 {
    	 HomePO = new HomePagePO(driver);
    	 home = new HomePage(driver);
    	 home.selectOfficeDetails(inputData, HomePO); 
    	 agencyPO = new AgencyAgentPO(driver);
    	 agency = new AgencyAndAgent(driver);
    	 agency.fillAgency(inputData, agencyPO);
    	 InsPO = new InsuredPO(driver);
    	 insured = new InsuredDetails(driver);
    	 insured.fillInsuredDetails(inputData, InsPO);
    	 location = new LocationDetails(driver);
    	 location.saveLocation(inputData); 	 	 
//			
			 carrier = new CarrierSelectionPage(driver); 
			 carrier.selectCarrier(inputData);
			  if(inputData.get("OfficeName").equals("Houston"))
			  { 
				covHouston = new CoveragesHouston(driver); 
				covHouston.updateCoverages(inputData); 
			  } 
			  else 
			  {
				  coverage = new BN100CoveragesPage(driver); 
				  coverage.updateCoverages(inputData); 
			  }
//			  	
			quote = new QuoteSummaryPage(driver); quote.getQuoteNumber(inputData);
			SubjQuote = new SubjectivityQuote(driver);
			SubjPO = new SubjecivityQuotePO(driver); 
			SubjQuote.SubjHandler(SubjPO,inputData);
			BindIssue = new BindIssue(driver);
			BindPO = new BindIssuePO(driver); 			 
			BindIssue.BindAndIssue(inputData,BindPO);
    	 
//	 		Fpolicy = new FindPolicy(driver);  
//	 		Fpolicy.FindPolicyHandler(inputData);


			EndoPO = new EndorsementPO(driver);
    		Endo = new Endorsement(driver);
			Endo.EndoHandler(inputData, EndoPO);

			if(inputData.get("OfficeName").equals("Boston"))
			{
	    		CancelBN100PO = new CancelReinstateBN100PO(driver);
			    CancelRei = new CancelAndReinstateBN100(driver);
	    		CancelRei.CanceReinstateHandler(inputData, CancelBN100PO);
			}
			else if(inputData.get("OfficeName").equals("Houston"))
            {
                CancelHoustonPO = new CancelReinstatePOHouston(driver);
                CancelHouston = new CancelAndReinstateHouston(driver);
                CancelHouston.CanceReinstateHandler(inputData, CancelHoustonPO);
            }
//    	 }
//    	 catch(Exception e)
//    	 {
//    		 e.printStackTrace();
//    	 }
     }
}