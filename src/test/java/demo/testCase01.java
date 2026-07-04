package demo;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testCase01 {
    ChromeDriver driver;

    @BeforeTest(alwaysRun = true)
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        ChromeDriverService service = new ChromeDriverService.Builder()
                .withSilent(true)
                .build();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(service, options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        if (driver != null)
            driver.quit();

    }

    @Test
    public void googleForm() {
        System.out.println("Starting the Test Case 01");
        driver.get(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        String epochStr = String.valueOf(Instant.now().getEpochSecond());

        // Find the input element and type the value
        List<WebElement> nameInputs = driver.findElements(By.xpath("//input[@jsname='YPqjbf']"));
        WebElement name = null;
        for (WebElement el : nameInputs) {
            if (el.isDisplayed() && el.isEnabled()) {
                name = el;
                break;
            }
        }
        if (name == null) {
            throw new RuntimeException("No visible/interactable name input found");
        }
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", name);
        name.click();
        name.sendKeys("Crio Learner");
        System.out.println("Value sent to the name field: Crio Learner");

        // Second text box -> epoch-based sentence

        String qaMessage = "I want to be the best QA Engineer!" + epochStr;

        WebElement practicing = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//textarea[@class='KHxj8b tL9Q4c']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", practicing);
        practicing.click();
        practicing.sendKeys(qaMessage);

        System.out.println("Value sent to the practicing field: " + qaMessage);

        // Select the radio button, checkboxes, dropdown, date and time fields

        // WebElement experienceRadio = driver.findElement(
        // By.xpath("//div[@role='radio' and
        // @aria-label='VERIFY_EXPERIENCE_OPTION_TEXT']"));
        // ((JavascriptExecutor)
        // driver).executeScript("arguments[0].scrollIntoView(true);", experienceRadio);
        // experienceRadio.click();

        List<WebElement> radioButtons = driver.findElements(By.xpath("//div[@role='radio']"));
        radioButtons.get(2).click();
        System.out.println("radio button clicked: " + getRadioButtonLabel(radioButtons.get(2)));

        // List<WebElement> checkboxes =
        // driver.findElements(By.xpath("//div[@role='checkbox']"));
        // checkboxes.get(5).click();
        // checkboxes.get(6).click();
        // checkboxes.get(8).click();

        String[] skillsToSelect = { "Java", "Selenium", "TestNG" };
        for (String skill : skillsToSelect) {
            selectOptionByVisibleText(wait, skill);

        }

        WebElement dropdownTrigger = driver.findElement(By.xpath("//div[@role='listbox']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdownTrigger);
        dropdownTrigger.click();
        // WebElement dropdownOption =
        // wait.until(ExpectedConditions.elementToBeClickable(
        // By.xpath("//div[@role='option' and @data-value='Mrs']")));
        // dropdownOption.click();

        WebElement dropdownOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='option' and @data-value='Mrs']")));
        dropdownOption.click();

        // Make sure the option list has actually closed before touching anything else
        // wait.until(ExpectedConditions.invisibilityOfElementLocated(
        //         By.xpath("//div[@role='option' and @data-value='Mrs']")));

        // 7. Date field -> current date minus 7 days, computed dynamically
        LocalDate targetDate = LocalDate.now().minusDays(7);
        // Google Forms native date inputs generally expect MM/dd/yyyy via sendKeys
        String formattedDate = targetDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateInput);
        dateInput.click();
        dateInput.sendKeys(formattedDate);
        System.out.println("Value sent to the date field: " + formattedDate);

        // 8. Time field -> 07:30, filling both hour and minute
        WebElement hourInput = driver.findElement(By.xpath("//input[@aria-label='Hour']"));
        hourInput.click();
        hourInput.sendKeys("07");

        WebElement minuteInput = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        minuteInput.click();
        minuteInput.sendKeys("30");

        // Some Google Forms time widgets also include an AM/PM select
        // WebElement meridiemInput =
        // driver.findElement(By.xpath("//div[@data-value='AM' or @data-value='PM']"));
        // meridiemInput.click();

        // 9. Submit
        WebElement submitButton = driver.findElement(By.xpath("//span[text()='Submit']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        submitButton.click();

        // 10. Capture and print the success/confirmation message
        WebElement confirmationMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='heading' and @aria-level='1']")));
        System.out.println("Form submission confirmation: " + confirmationMessage.getText());
    }

    private void selectOptionByVisibleText(WebDriverWait wait, String optionText) {
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='" + optionText + "']/ancestor::label")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
        option.click();
        System.out.println("Selected option: " + optionText);
    }

    private String getRadioButtonLabel(WebElement radioButton) {
        WebElement labelElement = radioButton.findElement(By.xpath("//div[@class='nWQGrd zwllIb']"));
        return labelElement.getText();
    }

}
