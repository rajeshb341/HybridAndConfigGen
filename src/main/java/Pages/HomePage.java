package Pages;

import java.io.IOException;
import java.util.HashMap;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import PageObjects.HomePagePO;


import Utils.UtilClass;

public class HomePage extends UtilClass {
	WebDriver driver;
	
	public static String offName;
	public HomePage(WebDriver driver) 
	{
		this.driver = driver;
	}
			
	public void selectOfficeDetails(HashMap<String,String> inputData, HomePagePO HomePO) throws InterruptedException, IOException
	{
		pageLoadWait(driver);		
		click(driver,HomePO.homeBtn);
		waitInSeconds(driver,2);		
				
		click(driver,HomePO.changeBtn);
		System.out.println("Office Name = "+inputData.get("OfficeName"));
		selectOffice(driver,HomePO.officeBtn,inputData.get("OfficeName"));
		
		Actions actions = new Actions(driver);
		
		HomePO.underwriterdropdown.click();
		System.out.println("AssignedUnderwriter Name = "+inputData.get("AssignedUnderwriter"));
		
		while (!HomePO.underwriterdropdown.getAttribute("value").isEmpty()) 
		{
            actions.sendKeys(Keys.BACK_SPACE).perform();
        }			
    	actions(driver).click(HomePO.underwriterdropdown).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();
    	waitInSeconds(driver, 2);
		noListDropdown(driver,HomePO.underwriterdropdown,inputData.get("AssignedUnderwriter"));
		click(driver,HomePO.updateBtn);	  
	}
}