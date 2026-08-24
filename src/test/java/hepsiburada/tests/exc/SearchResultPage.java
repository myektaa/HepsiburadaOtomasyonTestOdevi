package hepsiburada.tests.exc;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class SearchResultPage {

    String pcUrl = System.getenv("COMPUTER_URL");

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchBoxButton = By.id("searchBoxOld");
    private By searchInputButton = By.className("searchBarContent-UfviL0lUukyp5yKZTi4k");
    private By gridViewButton = By.cssSelector("[class*='grid-module_carouselGrid']");

    public SearchResultPage(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    public void selectSearchBox(){
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(searchBoxButton));
        searchBox.click();
    }

    public void enterSearchText(){
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInputButton));
        searchInput.sendKeys("Bilgisayar");
        searchInput.sendKeys(Keys.ENTER);
    }

    public void verifySearchResults(){
        wait.until(ExpectedConditions.urlToBe(pcUrl));
        Assert.assertEquals(driver.getCurrentUrl(), pcUrl, "Beklenen ana sayfa açılmadı.");
    }

    public void gridViewControl(){
        WebElement gridView = wait.until(ExpectedConditions.visibilityOfElementLocated(gridViewButton));
        Assert.assertTrue(gridView.isDisplayed(), "Grid görünümü bulunamadı!");
    }

}
