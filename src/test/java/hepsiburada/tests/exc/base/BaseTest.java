package hepsiburada.tests.exc.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.Collections;

public class BaseTest {

    protected String url = System.getenv("APP_URL");
    protected String pcUrl = System.getenv("COMPUTER_URL");
    protected String myCartPageUrl = System.getenv("MY_CART_PAGE_URL");
    protected String userMail = System.getenv("USER_MAIL");
    protected String userPassword = System.getenv("USER_PASSWORD");

    protected WebDriver driver;
    protected WebDriverWait wait;

    public void chromeOptions(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    public void closeDriver(){
        if(driver!=null){
            driver.quit();
        }
    }

}
