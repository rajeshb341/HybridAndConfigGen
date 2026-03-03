package Pages;

import java.util.HashMap;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import PageObjects.AgencyAgentPO;
import Utils.UtilClass;

public class AgencyAndAgent extends UtilClass 
{
       WebDriver driver;
       public AgencyAndAgent(WebDriver driver) 
       {
    	   this.driver = driver;
       }
       
       public void fillAgency(HashMap<String,String> inputData, AgencyAgentPO AgencyPO) throws Exception {
    	   click(driver,AgencyPO.quoteNow);
    	   loaderValidation(driver);  
    	   waitInSeconds(driver, 3);
    	   AgencyPO.AddOrFindIns(inputData.get("InsuredSelection")).click();
    	   loaderValidation(driver);
    	   agencySelect(driver,AgencyPO.AgencyIp,inputData.get("Agency_name"));    	   
    	   loaderValidation(driver);
    	   for(int i = 1; i <= 2; i++)
    	   {   
	    	   scrollActions(driver, AgencyPO.indvidualFname);
	    	   waitInSeconds(driver, 2);
    	   }
    	   
		   dropDownFunction(driver,AgencyPO.insType,inputData.get("Insured_Type"));  

//    	   try
//    	   {  
//    		   dropDownFunction(driver,AgencyPO.insType,inputData.get("Insured_Type"));  
//    	   }
//    	   catch(Exception e)
//    	   {
//    		   e.printStackTrace();
//        	   scroll(driver, AgencyPO.indvidualFname);
//    		   dropDownFunction(driver,AgencyPO.insType,inputData.get("Insured_Type"));  
//    	   }
		   loaderValidation(driver);   	
    	   scrollActions(driver, AgencyPO.insAddLine1);		   
		   waitInSeconds(driver, 2);	   
	    	      	   
    	 String ins_type = inputData.get("Insured_Type");

           Faker faker = new Faker();

           // Generate and enter First Name
           String firstName = faker.name().firstName();
           String lastName=faker.name().lastName();
    	   
	   	    if(ins_type.equals("Individual"))
	   	    {
	   	    	//enterData(driver, AgencyPO.indvidualFname, inputData.get("Insured_FirstName"));
                enterData(driver, AgencyPO.indvidualFname, firstName);

               // enterData(driver, AgencyPO.insLname, inputData.get("Insured_LastName"));
                Thread.sleep(3000);
                enterData(driver, AgencyPO.insLname, lastName);

                enterData(driver, AgencyPO.dob, inputData.get("Date_Of_Birth"));
		        //enterData(driver,phNo,inputData.get("Phone_Number"));
		        enterPhoneNumber(driver,AgencyPO.phNo,inputData.get("Phone_Number"));
		        selectAddress(driver,AgencyPO.insAddr,inputData.get("Insured_Address"),AgencyPO.address);             
	   	    }
	   	    
	   	    if(ins_type.equals("LLC/LLP/Corporation")) 
	   	    {
                enterData(driver, AgencyPO.indvidualFname, firstName);

                //enterData(driver,phNo,inputData.get("Phone_Number"));
	   	    	 selectAddress(driver,AgencyPO.insAddr,inputData.get("Insured_Address"),AgencyPO.address);
	   	    }
	   	    
	   	    if(ins_type.equals("Trust/Estate")) 
	   	    {
                enterData(driver, AgencyPO.indvidualFname, firstName);
	   	    	//enterData(driver,trusteeLname,inputData.get("Trust_Name"));
	   	    	selectAddress(driver,AgencyPO.insAddr,inputData.get("Insured_Address"),AgencyPO.address);
	   	    }	   
    	   scrollToEnd(driver,AgencyPO.nextBtn);
    	   click(driver,AgencyPO.nextBtn);
       }     	  
}