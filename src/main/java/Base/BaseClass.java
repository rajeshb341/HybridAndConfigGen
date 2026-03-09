package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

public WebDriver driver;

    public static String tempFolder, configFilePath = "";


    static{

        try
        {
            configFilePath = System.getProperty("user.dir") +"\\src\\main\\java\\Config\\Config.properties";
            String filepath = configFilePath;
            FileInputStream objFile = new FileInputStream(filepath);
            Properties prop = new Properties();
            prop.load(objFile);

            tempFolder = System.getProperty("user.dir") + prop.getProperty("DocTempFolder");

        } catch (Exception e) {
             e.printStackTrace();
        }

    }
    public  WebDriver browserLaunching() throws IOException {
		String filepath = System.getProperty("user.dir")+"\\src\\main\\java\\Config\\Config.properties";
		FileInputStream objFile = new FileInputStream(filepath);

		Properties prop = new Properties();
		prop.load(objFile);
		String browserName = prop.getProperty("browser").toLowerCase();
		switch(browserName) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
	        ChromeOptions chromeOptions = new ChromeOptions();

	        chromeOptions.setExperimentalOption("prefs", new java.util.HashMap<String, Object>()
	        {{
	           put("credentials_enable_service", false);
	           put("profile.password_manager_leak_detection", false);
	        }});
	        //chromeOptions.addArguments("--headless=new");
	        chromeOptions.addArguments("window-size=1920,1080");
	        chromeOptions.addArguments("--start-maximized");
	        chromeOptions.addArguments("--disable-extensions");
	        chromeOptions.addArguments("--disable-popup-blocking");
	        chromeOptions.addArguments("--profile.default_content_settings.popups=0");
	        chromeOptions.addArguments("--profile.default_content_settings.automatic_downloads=1");
	        chromeOptions.addArguments("--disable-notifications");
	        driver = new ChromeDriver(chromeOptions);
	        driver.get(prop.getProperty("url"));
	        break;

		case "edge":
			WebDriverManager.edgedriver().setup();
	        EdgeOptions edgeoptions = new EdgeOptions();
	        //edgeoptions.addArguments("--headless");
	       // edgeoptions.addArguments("--headless");
	        edgeoptions.addArguments("--start-maximized");
	        edgeoptions.addArguments("--disable-extensions");
	        edgeoptions.addArguments("--disable-popup-blocking");
	        edgeoptions.addArguments("--profile.default_content_settings.popups=0");
	        edgeoptions.addArguments("--profile.default_content_settings.automatic_downloads=1");
	        driver = new EdgeDriver(edgeoptions);
	        driver.get(prop.getProperty("url"));
	        break;
		}
    	return driver;
    }
}