package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.WebElement;
import java.util.logging.Level;

// import io.github.bonigarcia.wdm.WebDriverManager;
// import demo.wrappers.Wrappers;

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

        //System.setProperty("webdriver.chrome.driver", "chromedriver.exe");


        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        
// Disable the CDP logs and connection
        ChromeDriverService service = new ChromeDriverService.Builder()
        .withSilent(true)
        .build();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(service, options);

        driver.manage().window().maximize();
    }

    @Test(description = "xleetcode test case01")
    public void testCase01(){
        System.out.println("Starting the Test Case 1");
        driver.get("https://leetcode.com/");
        String title = driver.getTitle();
        if(title.equals("LeetCode - The World's Leading Online Programming Learning Platform")){
            System.out.println("Title Matched");
        }else{
            System.out.println("Title Not Matched");
        }   

    }
    //Launch the application
    //Goto problemset link
    //fetch the problemset and list the first 5 question on the problemset page
    @Test(description = "xleetcode test case02")
    public void testCase02() throws InterruptedException{
        System.out.println("Starting the Test Case 2");
        driver.get("https://leetcode.com/");
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
       By.xpath("//a[@href='/problemset/']")));
       element.click();
       Thread.sleep(3000);

       wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//div[contains(@class,'ellipsis line-clamp-1')]")));
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
            for(int i=0; i<5; i++){
                List<WebElement> questions = driver.findElements(By.xpath("//div[contains(@class,'ellipsis line-clamp-1')]"));
                String questionName = questions.get(i).getText();
                // Strip the leading "1358. " style prefix
                String questionTitleOnly = questionName.replaceFirst("^\\d+\\.\\s*", "");
                questions.get(i).click();
                String titleName = driver.getTitle();
                System.out.println("DEBUG -> questionName: [" + questionName + "], titleName: [" + titleName + "]");
                if(titleName.contains(questionTitleOnly)){
                    
                    System.out.println("Question Name: "+questionTitleOnly);
                }else{
                    System.out.println("Question Name and Title Name do not match");
                }
                driver.navigate().back();
                wait.until(ExpectedConditions.presenceOfElementLocated(
                         By.xpath("//div[contains(@class,'ellipsis line-clamp-1')]")));
            }
    }
    @Test(description = "xleetcode test case03")    
    public void testCase03() throws InterruptedException{
        System.out.println("Starting the Test Case 3");
        driver.get("https://leetcode.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//a[@href='/problemset/']")));
        element.click();
        Thread.sleep(3000);
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//div[contains(@class,'ellipsis line-clamp-1')]")));
             List<WebElement> questions = driver.findElements(By.xpath("//div[contains(@class,'ellipsis line-clamp-1')]"));
                String questionName = questions.get(1).getText();
                // Strip the leading "1358. " style prefix
                String questionTitleOnly = questionName.replaceFirst("^\\d+\\.\\s*", "");
                questions.get(1).click();
                String titleName = driver.getTitle();
                System.out.println("DEBUG -> questionName: [" + questionName + "], titleName: [" + titleName + "]");
                if(titleName.contains(questionTitleOnly)){
                    
                    System.out.println("Question Name: "+questionTitleOnly);
                }else{
                    System.out.println("Question Name and Title Name do not match");
                }
                // driver.navigate().back();
                // wait.until(ExpectedConditions.presenceOfElementLocated(
                //          By.xpath("//div[contains(@class,'ellipsis line-clamp-1')]")));
            }

    @Test(description = "xleetcode test case04")
    public void testCase04() throws InterruptedException{
        System.out.println("Starting the Test Case 4");
        driver.get("https://leetcode.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//a[@href='/problemset/']")));
        element.click();
        Thread.sleep(3000);
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//div[contains(@class,'ellipsis line-clamp-1')]")));
             List<WebElement> questions = driver.findElements(By.xpath("//div[contains(@class,'ellipsis line-clamp-1')]"));
                String questionName = questions.get(2).getText();
                // Strip the leading "1358. " style prefix
                String questionTitleOnly = questionName.replaceFirst("^\\d+\\.\\s*", "");
                questions.get(2).click();
                String titleName = driver.getTitle();
                System.out.println("DEBUG -> questionName: [" + questionName + "], titleName: [" + titleName + "]");
                if(titleName.contains(questionTitleOnly)){
                    
                    System.out.println("Question Name: "+questionTitleOnly);
                }else{
                    System.out.println("Question Name and Title Name do not match");
                }
        
        WebElement submitBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[.//span[text()='Submit']]")));
                submitBtn.click();
    

    WebElement loginMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//span[contains(.,'log in / sign up')]")));

    Assert.assertTrue(loginMessage.isDisplayed(),
            "'log in / sign up' message was not displayed");

    System.out.println("Verified message: " + loginMessage.getText());
    }
    
    @AfterTest
    public void endTest()
    {
       if(driver!=null)
        driver.quit();

    }
}