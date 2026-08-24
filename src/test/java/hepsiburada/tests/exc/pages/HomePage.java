package hepsiburada.tests.exc.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private String url = System.getenv("APP_URL");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openHomePage(){
        driver.get(url);
    }

    public void verifyHomePage() {
        wait.until(ExpectedConditions.urlMatches(url));
        Assert.assertEquals(driver.getCurrentUrl(), url, "Beklenen ana sayfa açılmadı.");
    }
}
