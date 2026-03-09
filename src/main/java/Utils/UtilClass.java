package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.BaseClass;
import PageObjects.BindIssuePO;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UtilClass extends BaseClass
{

    public static String qNo = "";

    public void getValue(String value)
    {
        this.qNo = value;
    }

	protected WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	   public void waitToBeVisible(WebDriver driver, WebElement element) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
	        wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    public void waitToBeClickable(WebDriver driver, WebElement element) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	    }
	    public static Actions actions(WebDriver driverReference) {

	        return new Actions(driverReference);

	    }
	   
	    public void ClickAndAselectDropDown(WebDriver driver,WebElement element, WebElement DropDownEle) 
	    {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
	    	wait.until(ExpectedConditions.elementToBeClickable(element));
	    	element.click();
	    	wait.until(ExpectedConditions.elementToBeClickable(DropDownEle));
	    	DropDownEle.click();
	    }
	    
	    public void scrollUp(WebDriver driver, WebElement element) 
	    {

	        loaderValidation(driver);
	        // ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", element);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", element);
	        // Scroll the page to bring the element into view
	    }
	    
	    
	    public void scrollAndMove(WebDriver driver, WebElement element) 
	    {
	    	
	        // Scroll & Move To The Element - If Exception Occurs Wait & Click
	        try {
	            
	        	actions(driver).scrollToElement(element)
	                    .moveToElement(element)
	                    .perform();
	        	//System.out.println("Inside customs scroll");
	        } catch (Exception e) {
	        	actions(driver).pause(Duration.ofSeconds(5))
	                    .scrollToElement(element)
	                    .moveToElement(element)
	                    .perform();
	        }
	    }
	    
	    
	    public void scrollToElement(WebDriver driver,WebElement element) {
	    	 JavascriptExecutor js = (JavascriptExecutor) driver;
	    	 js.executeScript("arguments[0].scrollIntoView(true);", element);
	    }
	    
	    
	    public void loaderValidation(WebDriver driver) {

	        if (isLoaderPresent(driver)) {
	            FluentWait<WebDriver> wait = new FluentWait<>(driver)
	                    .withTimeout(Duration.ofMinutes(3))
	                    .pollingEvery(Duration.ofMillis(250))
	                    .ignoring(NoSuchElementException.class, StaleElementReferenceException.class);
	            
	            //System.out.println("Hi inside loader validation");

	            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='custom-loader-container']")));
	        }

	    }
	    
	    public boolean isLoaderPresent(WebDriver driver) {

	        try {
	            return driver.findElement(By.xpath("//div[@class='custom-loader-container']")).isDisplayed();
	        } catch (NoSuchElementException | StaleElementReferenceException e) {
	            return false;
	        }

	    }
	    
	    public void enterData(WebDriver driver, WebElement element, String string) {
	        loaderValidation(driver);
	        waitToBeVisible(driver, element);
	        waitToBeClickable(driver, element);
	        scrollAndMove(driver, element);

	    	    element.sendKeys(string);
	            loaderValidation(driver);
	        }
	    
	    
	    public void click(WebDriver driver, WebElement element) 
	    {
	        loaderValidation(driver);
	        waitToBeVisible(driver, element);
	        waitToBeClickable(driver, element);

	        // If Element Is Displayed - Click
	        if ((isWebElementDisplayed(driver, element)) && element.isEnabled()) {
	            try {
	                scrollAndMove(driver, element);
	                element.click();
	                loaderValidation(driver);
	            } catch (ElementClickInterceptedException ECI) {
	                loaderValidation(driver);
	                driver.findElement(By.xpath("//h6[text()='uiuxunderwriter']")).click();
	                getActions(driver).pause(Duration.ofSeconds(1)).perform();
	                for (int i = 0; i < 3; i++) {
	                    getActions(driver).sendKeys(Keys.ARROW_DOWN).perform();
	                }
	                getActions(driver).pause(Duration.ofSeconds(1)).perform();
	                try {
	                    element.click();
	                } catch (Exception e) {
	                    getActions(driver).sendKeys(Keys.ESCAPE).sendKeys(Keys.END).perform();
	                    //System.out.println("Inside exception click");
	                    customClick(driver, element);
	                }
	                loaderValidation(driver);
	            }

	        }
	    }
	    
	    public void customClick(WebDriver driver, WebElement element) {

	        // To Check Loader & Validate
	        loaderValidation(driver);
	        //System.out.println("Inside custom click");

	        // Scroll & Move To The Element
	        scrollAndMove(driver, element);

	        // Click The Element
	        try {
	            element.click();
	            //System.out.println("Inside try");
	        } catch (Exception e) {
	        	scrollAndMove(driver, element);
	            actions(driver).click(element).build().perform();         
	            //System.out.println("Inside catch");
	        }

	    }
	    public Actions getActions(WebDriver driver) {
	        return new Actions(driver);
	    }
	    
	    public boolean isWebElementDisplayed(WebDriver driver, WebElement element) {
	        waitToBeVisible(driver, element);
	        return element.isDisplayed();
	    }
	    
	    public void agencySelect(WebDriver driver,WebElement element,String string) {
	    	    loaderValidation(driver);
		        waitToBeVisible(driver, element);
		        waitToBeClickable(driver, element);
		        
		        element.sendKeys(string);
		        actions(driver).pause(Duration.ofSeconds(5)).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
		        
	    }

	    
	  public void scrollToEnd(WebDriver driver,WebElement element) {
	    	  JavascriptExecutor js = (JavascriptExecutor) driver;
	    	  try {

				  js.executeScript("arguments[0].scrollIntoView(true);", element);
				  js.executeScript("arguments[0].scrollIntoView();", element);
				  js.executeScript(
						  "window.scrollTo({ top: document.body.scrollHeight, behavior: 'instant' });"
				  );
	    	  //System.out.println("Inside scroll end");
	    	  }catch(Exception e) {
				  js.executeScript("arguments[0].scrollIntoView(true);", element);
		    	  js.executeScript("arguments[0].scrollIntoView();", element);
				  js.executeScript(
						  "window.scrollTo({ top: document.body.scrollHeight, behavior: 'instant' });"
				  );
	    	  }
	    }


    public void scrollToEnds(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("window.scrollTo({ top: document.body.scrollHeight, behavior: 'instant' });");
    }
	    
	    public void scrollActions(WebDriver driver,WebElement element) {
	    	actions(driver).pause(Duration.ofSeconds(5)).scrollToElement(element).build().perform();
	    }
	    
	    public void dropDownFunction(WebDriver driver, WebElement parentElement, String option) {
	        if (option != null && !option.isEmpty()) {
	            loaderValidation(driver);
	            scrollAndMove(driver, parentElement);
	            waitToBeVisible(driver, parentElement);
	            waitToBeClickable(driver, parentElement);
	            Actions actions = new Actions(driver);
	            click(driver, parentElement);
	            WebElement dropdownElement;

	            try {
	                actions.pause(Duration.ofSeconds(5)).perform();
	                dropdownElement = driver.findElement(By.xpath("//li[@data-value='" + option + "']"));
	            } catch (Exception E) {

	                actions.sendKeys(Keys.HOME).scrollToElement(parentElement).pause(Duration.ofSeconds(5)).perform();
	                dropdownElement = driver.findElement(By.xpath("//li[text()='" + option + "']"));
	            }
	            click(driver, dropdownElement);
	        }
	    }
	    
	    public void selectAddress(WebDriver driver,WebElement element,String data,WebElement child) {
	    	waitToBeVisible(driver, element);
            waitToBeClickable(driver, element);
            element.sendKeys(data);
            actions(driver).pause(Duration.ofSeconds(5)).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
            click(driver,child);
           
	    }
	    
	    public void selectDate(WebDriver driver, WebElement datePicker, String date) {

	        if (date == null || date.isEmpty()) {
	            return; // Skip selecting date if input date is not provided
	        } else {
	            try {
	                loaderValidation(driver);
	                click(driver, datePicker);
	                // Get the current value of the date picker
	                String screenDate = datePicker.getAttribute("value");

	                // Handling exception if the date picker field does not contain any value
	                if (screenDate == null || screenDate.isEmpty()) {
	                    screenDate = new SimpleDateFormat("MM/dd/yyyy").format(new java.util.Date());
	                }

	                String[] screenSplitter = screenDate.split("/");

	                if (screenSplitter.length != 3) {
	                    throw new IllegalArgumentException("Invalid date format in date picker");
	                }

	                String ssMonth = screenSplitter[0];
	                String ssYear = screenSplitter[2];

	                String[] inputSplitter = date.split("/");

	                if (inputSplitter.length != 3) {
	                    throw new IllegalArgumentException("Invalid date format in input date");
	                }

	                String inMonth = inputSplitter[0];
	                String inDate = inputSplitter[1];
	                String inYear = inputSplitter[2];

	                if (inMonth.startsWith("0")) {
	                    inMonth = String.valueOf(inMonth.charAt(1));
	                }

	                if (inDate.startsWith("0")) {
	                    inDate = String.valueOf(inDate.charAt(1));
	                }

	                // Year
	                if (!ssYear.equals(inYear)) {
	                    loaderValidation(driver);
	                    try {
	                        click(driver, driver.findElement(By.xpath("//h6[normalize-space()='" + ssYear + "']")));
	                    } catch (NoSuchElementException Nse) {
	                        click(driver, driver.findElement(By.xpath("//h6[normalize-space()='2006']")));
	                    }
	                    click(driver, driver.findElement(By.xpath("//div[normalize-space()='" + inYear + "']")));
	                }

	                // Month
	                int diff = Integer.parseInt(ssMonth) - Integer.parseInt(inMonth);
	                if (diff < 0) {
	                    for (int i = diff; i < 0; i++) {
	                        loaderValidation(driver);
	                        WebElement btnForwards = driver.findElement(By.xpath("//div[@class='MuiPickersCalendarHeader-switchHeader']//button[2]"));
	                        click(driver, btnForwards);
	                    }
	                } else if (diff > 0) {
	                    for (int i = 0; i < diff; i++) {
	                        loaderValidation(driver);
	                        WebElement btnBackwards = driver.findElement(By.xpath("//div[@class='MuiPickersCalendarHeader-switchHeader']//button[1]"));
	                        click(driver, btnBackwards);
	                    }
	                }

	                // Date
	                loaderValidation(driver);
	                click(driver, driver.findElement(By.xpath("//button[not(contains(@class, 'hidden'))]//p[normalize-space()='" + inDate + "']")));

	                // Click OK Button
	                loaderValidation(driver);
	                click(driver, driver.findElement(By.xpath("//span[normalize-space()='OK']")));

	            } catch (NoSuchElementException NSE) {
	                //log.error(NSE.getMessage());
	                datePicker.sendKeys(date);

	            }
	        }
	    }
	    
	    public void scroll(WebDriver driver, WebElement element) {

	        loaderValidation(driver);
	        // ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", element);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	        // Scroll the page to bring the element into view
	    }
	    
	    
	    public void scrollToCenter(WebDriver driver, WebElement element) {

	    	((JavascriptExecutor) driver).executeScript(
	    		    "arguments[0].scrollIntoView({block: 'center', inline: 'center'});", 
	    		    element);
	    }
	    
	    public void pageLoadWait(WebDriver driver) {
	    	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(4));
	    }
	    
	    public void waitInSeconds(WebDriver driver, int seconds) {
	        actions(driver)
	                .pause(Duration.ofSeconds(seconds)).perform();
	    }
	    
	    public void noListDropdown(WebDriver driver,WebElement element,String data) 
	    {
	    	JavascriptExecutor js = (JavascriptExecutor) driver;
	    	actions(driver).click(element).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();
	    	element.sendKeys(data);
	    	actions(driver).pause(Duration.ofSeconds(5)).click(element).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
	    	waitInSeconds(driver,5);
	    	js.executeScript("arguments[0].setAttribute('aria-activedescendant', arguments[0]);", element);
	    }
	    
	    public void selectOffice(WebDriver driver,WebElement element,String option) 
	    {
	    	JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", element);
			waitInSeconds(driver,4);
			actions(driver).pause(Duration.ofSeconds(5)).click(element).sendKeys(Keys.ARROW_DOWN).build().perform();
			WebElement dropdown = driver.findElement(By.xpath("//li[@data-value='" + option + "']"));
			click(driver,dropdown);
	    }
	    
	    public void clickusingActions(WebDriver driver,WebElement element) 
	    {
	    	actions(driver).click(element).build().perform();
	    }
	    
	    public void enterPhoneNumber(WebDriver driver, WebElement element, String string) 
	    {
	        loaderValidation(driver);
	        waitToBeVisible(driver, element);
	        waitToBeClickable(driver, element);
	        click(driver, element);
	        if ((isWebElementDisplayed(driver, element)) && element.isEnabled()) 
	        {
	            for (char digit : string.toCharArray()) {
	                element.sendKeys(Character.toString(digit));
	                loaderValidation(driver);
	            }
	        }
	    }
	    
	    public String takeScreenShot(WebDriver driver) {
	    	String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
	    	String ScreenShotPath = "D:\\Failed ScreenShots\\"+timestamp+".jpg";
			File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			try {
				FileUtils.copyFile(scrFile, new File(ScreenShotPath));
			}catch(IOException e) {
				e.printStackTrace();
			}	    	
	    	return ScreenShotPath;	    	
	    }
	    
	    public static String openConfig(String currProperty) throws IOException 
	    {
            String filepath = System.getProperty("user.dir")+"\\src\\main\\java\\Config\\Config.properties";
			FileInputStream objFile = new FileInputStream(filepath);
			Properties prop = new Properties();
			prop.load(objFile);
			String value = prop.getProperty(currProperty);		
	    	return value;	    	
	    }
	    
	    public void waitUntilToastifyDisappears(WebDriver driver,WebElement element) 
	    {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
	    	wait.until(ExpectedConditions.invisibilityOf(element)); 
	    }
	    
	    public void scrollUsingFor(WebDriver driver, String scrollDirection, int times)
	    {
	    	loaderValidation(driver);
	        waitToBeClickable(driver,driver.findElement(By.xpath("//*[@name='nextButton']")));
	        driver.findElement(By.xpath("//*[@name='nextButton']")).click();

	        for (int i=0;i<=times;i++){
	            if(scrollDirection.equalsIgnoreCase("Up")){
	                actions(driver).sendKeys(Keys.ARROW_UP).perform();
	            }else if(scrollDirection.equalsIgnoreCase("Down")){
	                actions(driver).sendKeys(Keys.ARROW_DOWN).perform();

	            }
	        }
	    }
	    
}
