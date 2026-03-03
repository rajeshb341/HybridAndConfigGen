package Pages;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Utils.UtilClass;

public class LoginPage extends UtilClass {
 
	
	WebDriver driver;
	String username;
	String pwd;

	 public LoginPage(WebDriver driver) 
	 {
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	 }
	 
	     @FindBy(id = "email")
	     WebElement Username;
	    
	    @FindBy(id = "password")
	     WebElement Password;
    
	    @FindBy(xpath = "//*[@type='submit']")
	     WebElement LoginButton;   
	    
	    public void getCredentials() throws IOException {
	     //	String filepath = "D:\\Automation Scripts\\NonConfigured\\src\\main\\java\\Config\\Config.properties";
			///FileInputStream objFile = new FileInputStream(filepath);
			//Properties prop = new Properties();
			//prop.load(objFile);

	    	username = openConfig("username");
	    	pwd=openConfig("password");
			// username = prop.getProperty("username");
			// pwd = prop.getProperty("password");
			
			enterData(driver,Username,username);
			enterData(driver,Password,pwd);
			click(driver,LoginButton);
	    }
	

}

