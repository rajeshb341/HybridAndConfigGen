package Pages;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.ExcelOperations;
import Utils.UtilClass;

public class QuoteSummaryPage extends UtilClass{
	WebDriver driver;
	public QuoteSummaryPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//label[text()='Quote Number -']//following-sibling::p")
	WebElement quoteNo;
	
	@FindBy(xpath="//button[@name='CreateQuoteProposal']")
	WebElement offerQuote;
	
	@FindBy(xpath="	//input[@name='CarrierQuoteNumber']")
	WebElement carrQuoteNo;
	
	@FindBy(xpath="//button[@name='CreateQuoteCoverLetter']")
	WebElement createQuote;
	
	public void getQuoteNumber(HashMap<String,String> inputData) throws IOException {		
		loaderValidation(driver);
		String quoteNum = quoteNo.getText();
		System.out.println(quoteNum);
		String currSno = inputData.get("Sno");
		int currRow = Integer.parseInt(currSno);
		ExcelOperations.writeData(currRow,quoteNum);

//        getValue(quoteNum);
	}
}