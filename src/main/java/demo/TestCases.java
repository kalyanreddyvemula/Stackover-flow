package demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import java.util.logging.Level;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    // TODO: Write Test Cases Here

     public void testCase01(){
     System.out.println("Start Test case: testCase01");
     driver.get("https://stackoverflow.com/");
    String url = driver.getCurrentUrl();

    if(url.contains("stackoverflow")){
        System.out.println("URL verified");
    }else{
        System.out.println("URL Not verified");
    }
     System.out.println("end Test case: testCase01");
    }

    public void testCase02(){
    System.out.println("Start Test case: testCase02");

    driver.get("https://stackoverflow.com/");

    String url = driver.getCurrentUrl();

    if(url.contains("stackoverflow")){
        System.out.println("URL verified");
    }else{
        System.out.println("URL Not verified");
    }

    WebElement searchBar = driver.findElement(By.xpath("//input[@name='q']"));
    searchBar.click();
    searchBar.sendKeys("Python list comprehension");
    searchBar.sendKeys(Keys.ENTER);

    WebElement textResults = driver.findElement(By.xpath("//div[@class = 's-post-summary--content']"));
    String textContain =  textResults.getText();
    if(textContain.contains("Python")){
        System.out.println("Python Displayed in results");
    }else{
        System.out.println("Python not displayed in results");
    }
    System.out.println("End test case: testcase02");
    
    }

    public void testCase03(){
    System.out.println("Start Test case: testCase03");

    driver.get("https://stackoverflow.com/");

    String url = driver.getCurrentUrl();

    if(url.contains("stackoverflow")){
        System.out.println("URL verified");
    }else{
        System.out.println("URL Not verified");
    }

    WebElement tags = driver.findElement(By.xpath("//a[@href='/tags']"));
    tags.click();

    WebElement searchTag = driver.findElement(By.xpath("//input[@class='s-input s-input__search h100 js-tag-filter']"));
    searchTag.click();
    searchTag.sendKeys("javascript");
    searchTag.sendKeys(Keys.ENTER);


   
    List<WebElement> allLinks = driver.findElements(By.xpath("//div[@id='tags-browser']/div/div/div/a"));

    boolean textFound = false;

    for (WebElement link : allLinks) {
            String text = link.getText().trim();
            if (text.equalsIgnoreCase("javascript")) {
                textFound = true;
                System.out.println("Text found: " + text);
                break;
            }
        }

        if (textFound) {
            System.out.println(" Javascript is displayed");
        } else {
            System.out.println("Javascript is not displayed");
        }

            
        System.out.println("End test case: testcase03");
    }

    public void testcase04(){

    System.out.println("Start Test case: testCase04");

    driver.get("https://stackoverflow.com/");

    String url = driver.getCurrentUrl();

    if(url.contains("stackoverflow")){
        System.out.println("URL verified");
    }else{
        System.out.println("URL Not verified");
    }

    WebElement questions = driver.findElement(By.xpath("//span[text()='Questions']"));
    questions.click();

    WebElement more = driver.findElement(By.xpath("(//span[@class = 's-btn--text'])[5]"));
    more.click();

    WebElement scores = driver.findElement(By.xpath("//a[@href='/questions?tab=Votes']"));
    scores.click();
 
    List<Integer> scores1 = new ArrayList<>();
    List<WebElement> sortScore = driver.findElements(By.xpath("//div[@class='s-post-summary    js-post-summary']/div/div[1]/span[1]"));

    for (WebElement ss : sortScore) {
        
        String scoreText = ss.getText().replaceAll(",", "").trim();
        try {
            int score = Integer.parseInt(scoreText);
            scores1.add(score);
        } catch (NumberFormatException e) {
            System.out.println("Invalid score value: " + scoreText);
        }
    }
    System.out.println(scores1);

    Collections.sort(scores1);
    System.out.println(scores1);
    Collections.reverse(scores1);
    System.out.println(scores1);
    



    }

}

    
