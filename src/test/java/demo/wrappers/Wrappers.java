package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    private WebDriver driver;
   private WebDriverWait wait;
   public Wrappers(WebDriver driver) {
       this.driver = driver;
       this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   }
   // Launch a URL
   public void launchUrl(String url) {
       driver.get(url);
   }
   // Enter text into a field
   public void enterText(By locator, String text) {
       WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
       element.clear();
       element.sendKeys(text);
   }
   // Click an element
   public void clickElement(By locator) {
       WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
       element.click();
   }
   // Select dropdown option by visible text (Google Forms style)
   public void selectDropdownOption(By dropdownLocator, String optionText) {
       clickElement(dropdownLocator);
       clickElement(By.xpath("//span[text()='" + optionText + "']"));
   }
   // Handle alerts
   public void acceptAlert() {
       Alert alert = wait.until(ExpectedConditions.alertIsPresent());
       alert.accept();
   }
   public String getText(By locator) {
       WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
       return element.getText();
   }


}
