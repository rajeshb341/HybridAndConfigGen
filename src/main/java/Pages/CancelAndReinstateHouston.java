package Pages;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import PageObjects.CancelReinstatePOHouston;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Utils.*;

public class CancelAndReinstateHouston extends UtilClass {

    WebDriver driver;
    WebDriverWait wait;
    public String StringEndEffectiveDate;
    public String StringExpEffectiveDate;

    public CancelAndReinstateHouston(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // Fix 1: initialize after driver is set
    }

    public void CanceReinstateHandler(HashMap<String, String> inputData, CancelReinstatePOHouston CancelPOHouston) throws Exception {

        pageLoadWait(driver);
        waitToBeVisible(driver, CancelPOHouston.PolEffDate);
        StringEndEffectiveDate = CancelPOHouston.PolEffDate.getText();
        StringExpEffectiveDate = CancelPOHouston.PolExpDate.getText();
        click(driver, CancelPOHouston.EndoNavBar);
        pageLoadWait(driver);
        waitInSeconds(driver, 3);

        try {
            scrollToEnd(driver, CancelPOHouston.AddEndoBtn);
        } catch (Exception e) {
            System.out.println("Endorsement is InProgress");
        }

        waitToBeVisible(driver, CancelPOHouston.EndoNavBar);

        String currSno = inputData.get("Sno");
        int currRow = Integer.parseInt(currSno);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        Actions action = new Actions(driver);

        // Fix 2: Collect endorsement rows
        List<WebElement> EndoCount = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            System.out.println("The value of i = " + i);
            EndoCount.addAll(driver.findElements(By.xpath(
                    "((//tr[contains(@class,'FocusAnchor_endorsementlist_dataList')]//td)[1]//p)[" + i + "]")));
        }

        int Count = EndoCount.size();
        System.out.println("No of Endorsement = " + Count);

        if (Count >= 1) {
            System.out.println("Policy got endorsed");
            StringEndEffectiveDate = CancelPOHouston.EndoEffDate(Count).getText();
        } else {
            System.out.println("Policy not endorsed");
        }

        scrollToElement(driver, CancelPOHouston.RenewalNavBar);
        click(driver, CancelPOHouston.CancelNavBar);
        pageLoadWait(driver);

        action.moveToElement(CancelPOHouston.PremiumHeader).perform();
        WebElement body = driver.findElement(By.tagName("body"));
        action.moveToElement(body, 0, 0).perform();

        // Fix 3: Premium calculation
        String BasePremiumwithDollar = CancelPOHouston.BasePremiumElement.getText();
        String RemoveDollar = BasePremiumwithDollar.replace("$", "").replace(",", "");
        String BasePremium = inputData.get("CancelBasePremium");
        double BasePremiumFromExcel = Double.parseDouble(BasePremium);
        double BasePremiumFromUI = Double.parseDouble(RemoveDollar);
        double IntBasePremium = Math.min(BasePremiumFromExcel, BasePremiumFromUI); // Fix 3: simplified min logic
        String ActualBasePremium = String.valueOf(IntBasePremium);

        scrollToEnd(driver, CancelPOHouston.CancelProceedBtn);

        LocalDate EndorsementEffectiveDate = LocalDate.parse(StringEndEffectiveDate, formatter);
        LocalDate PolicyExpiryDate = LocalDate.parse(StringExpEffectiveDate, formatter);

        String CancelEffDateInput = inputData.get("CancelEffectiveDate");
        LocalDate CancelEffectiveDate = LocalDate.parse(CancelEffDateInput, formatter);
        String CEffDate = CancelEffectiveDate.format(formatter);

        System.out.println("EndorsementEffectiveDate = " + EndorsementEffectiveDate + " | CancelEffectiveDate = " + CancelEffectiveDate);

        // Fix 4: Adjust cancel date if endorsement is on or after cancel date
        if (EndorsementEffectiveDate.isAfter(CancelEffectiveDate) || EndorsementEffectiveDate.isEqual(CancelEffectiveDate)) {
            CancelEffectiveDate = EndorsementEffectiveDate.plusDays(1);
            CEffDate = CancelEffectiveDate.format(formatter);
        }

        LocalDate CffDate = LocalDate.parse(CEffDate, formatter);
        if (CffDate.isAfter(PolicyExpiryDate)) {
            CffDate = PolicyExpiryDate.minusDays(5);
        }

        String CanceStringEffDate = CffDate.format(formatter); // Fix 5: use formatter instead of String.valueOf
        System.out.println("Cancel EffectiveDate as string: " + CanceStringEffDate);

        dropDownFunction(driver, CancelPOHouston.CancelType, inputData.get("CancelType"));
        pageLoadWait(driver);
        waitInSeconds(driver, 3);

        String CancelEffDateValidation = CancelPOHouston.CancelEffDate.getAttribute("value");
        List<WebElement> DateValidationMsg = new ArrayList<>();

        if (!CancelEffDateValidation.equals(CancelEffDateInput) || CancelEffDateValidation.isEmpty()) {
            actions(driver).click(CancelPOHouston.CancelEffDate)
                    .keyDown(Keys.CONTROL).sendKeys("a")
                    .keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE)
                    .build().perform();
            enterData(driver, CancelPOHouston.CancelEffDate, CanceStringEffDate);
            pageLoadWait(driver);
            waitInSeconds(driver, 2);
            scrollToElement(driver, CancelPOHouston.CancelProceedBtn);
            if (!inputData.get("CancelType").equals("Flat Rate")) {
                click(driver, CancelPOHouston.BasePremiumInput);
            }
            waitInSeconds(driver, 3);
        }

        waitInSeconds(driver, 2);
        pageLoadWait(driver);
        dropDownFunction(driver, CancelPOHouston.CancelReason, inputData.get("CancelReason"));
        pageLoadWait(driver);
        waitInSeconds(driver, 2);

        if (inputData.get("CancelType").equals("MinimumEarnedPremium")) {
            enterData(driver, CancelPOHouston.MEPInput, "15");
            pageLoadWait(driver);
        }

        if (!inputData.get("CancelType").equals("Flat Rate")) {
            enterData(driver, CancelPOHouston.BasePremiumInput, ActualBasePremium);
            pageLoadWait(driver);
            for (int i = 1; i < 3; i++) {
                DateValidationMsg = driver.findElements(By.xpath("//*[text()='Enter a valid date']"));
                if (!DateValidationMsg.isEmpty()) {
                    actions(driver).click(CancelPOHouston.CancelEffDate)
                            .keyDown(Keys.CONTROL).sendKeys("a")
                            .keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE)
                            .build().perform();
                    enterData(driver, CancelPOHouston.CancelEffDate, CEffDate);
                    pageLoadWait(driver);
                    CancelPOHouston.BasePremiumInput.click();
                }
            }
        }

        scrollToElement(driver, CancelPOHouston.CancelProceedBtn);
        click(driver, CancelPOHouston.CancelProceedBtn);
        pageLoadWait(driver);
        waitInSeconds(driver, 3);

        scroll(driver, CancelPOHouston.CancelSummaryText);
        scrollToElement(driver, CancelPOHouston.IssueCanceBtn);
        click(driver, CancelPOHouston.IssueCanceBtn);
        pageLoadWait(driver);

        waitToBeVisible(driver, CancelPOHouston.EndoNavBar);
        scrollToEnd(driver, CancelPOHouston.RenewalNavBar);
        click(driver, CancelPOHouston.CancelNavBar);
        scrollToEnd(driver, CancelPOHouston.ReqReiBtn);
        dropDownFunction(driver, CancelPOHouston.ReiReason, inputData.get("ReinstateReason"));
        pageLoadWait(driver);
        waitInSeconds(driver, 3);

        click(driver, CancelPOHouston.ReqReiBtn);
        pageLoadWait(driver);

        try {
            scroll(driver, CancelPOHouston.ReiSummaryText);
            scrollToElement(driver, CancelPOHouston.ReiPolBtn);
        } catch (Exception e) {
            waitInSeconds(driver, 3);
            scrollToElement(driver, CancelPOHouston.ReiPolBtn);
        }

        click(driver, CancelPOHouston.ReiPolBtn);
        pageLoadWait(driver);
        waitToBeVisible(driver, CancelPOHouston.EndoNavBar);

        String QuoteNo = inputData.get("QuoteNum");
        System.out.println("CancelAndReinstatedSuccessfully = " + QuoteNo);
    }
}