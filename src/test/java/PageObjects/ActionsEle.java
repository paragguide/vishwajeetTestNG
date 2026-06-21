package PageObjects;

import java.time.Duration;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionsEle extends BasePage {

    public ActionsEle(WebDriver driver) {
        super(driver);
    }

    public void enterText(WebElement ele, String value, WebDriverWait wait) {
        int attem = 0;
        while (attem <= 4) {
            try {
                wait.until(ExpectedConditions.visibilityOf(ele)).sendKeys(value);
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying enterText due to Stale Element: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Exception in enterText: " + e.getMessage());
            }
            attem++;
        }
    }

    public void Buttonpress(WebElement ele, WebDriverWait wait) {
        int attem = 0;
        while (attem <= 4) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying Buttonpress due to Stale Element: " + e.getMessage());
            } catch (Exception e) {
                // Sometimes click is intercepted, wait a bit and retry
                try { Thread.sleep(500); } catch (InterruptedException ex) {}
            }
            attem++;
        }
    }

    public String TextEle(WebElement ele, WebDriverWait wait) {
        int attem = 0;
        while (attem <= 4) {
            try {
                wait.until(ExpectedConditions.visibilityOf(ele));
                return ele.getText();
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying TextEle due to Stale Element.");
            }
            attem++;
        }
        return "";
    }

    // New method to handle the "Do you want to proceed" popup dynamically
    public void handlePopupIfPresent(WebElement yesBtn, WebDriverWait wait) {
        try {
            // Short wait specifically for the popup to avoid slowing down execution if it's not there
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            if (shortWait.until(ExpectedConditions.visibilityOf(yesBtn)).isDisplayed()) {
                yesBtn.click();
                System.out.println("Popup detected and 'Yes' clicked.");
            }
        } catch (Exception e) {
            // Popup did not appear, ignore and continue
        }
    }
}