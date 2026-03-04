package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }
    @Test
   public void testCase01(){
       Wrappers wrapper = new Wrappers(driver);
       wrapper.launchUrl("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
       wrapper.enterText(By.xpath("//input[@type='text']"), "Crio Learner");
       wrapper.enterText(By.xpath("//textarea[@aria-label='Your answer']"), "I want to be the best QA Engineer! 1710572021");
       wrapper.clickElement(By.xpath("//div[@role='radio' and @aria-label='0 - 2']"));
       wrapper.clickElement(By.xpath("(//div[@role='checkbox'])[1]"));
       wrapper.clickElement(By.xpath("(//div[@role='checkbox'])[2]"));
       wrapper.clickElement(By.xpath("(//div[@role='checkbox'])[4]"));
       // Open dropdown
       wrapper.clickElement(By.xpath("//div[@role='listbox']"));


       // Select Mrs
       wrapper.clickElement(By.xpath("//div[@role='option' and @data-value='Mrs']"));
       // Current date minus 7 days
       java.time.LocalDate date = java.time.LocalDate.now().minusDays(7);
       String formattedDate = date.toString();


       // Enter date
       wrapper.enterText(By.xpath("//input[@type='date']"), formattedDate);
       //wrapper.enterText(By.xpath("//input[@type='time']"), "07:30");
       wrapper.enterText(By.xpath("//input[@aria-label='Hour']"), "7");
       wrapper.enterText(By.xpath("//input[@aria-label='Minute']"), "30");       
       // Wait a moment for AM/PM selector to appear and click on time input first
    //    try {
    //        Thread.sleep(1000);
    //    } catch (InterruptedException e) {
    //        e.printStackTrace();
    //    }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-label='Hour']")));
       wrapper.clickElement(By.xpath("//input[@aria-label='Hour']"));       
       //wrapper.clickElement(By.xpath("//div[@role='listbox' and @aria-label='AM/PM']//div[text()='AM']"));
       //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox' and @aria-label='AM/PM']//div[text()='AM']")));
        //wrapper.clickElement(By.xpath("//div[@role='listbox' and @aria-label='AM/PM']//div[text()='AM']"));
       wrapper.clickElement(By.xpath("//span[text()='Submit']"));
       
       wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Thanks for your response')]")));
       // Get success message using wrapper
       String successMessage = wrapper.getText(By.xpath("//div[contains(text(),'Thanks for your response')]"));
        System.out.println(successMessage);
   }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}