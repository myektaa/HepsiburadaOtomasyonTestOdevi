package hepsiburada.tests.exc.pages;

import hepsiburada.tests.exc.locator.Locator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By clickAddButton = Locator.get("ProductPage", "clickAddButton");
    private By closeWindowButton = Locator.get("ProductPage", "closeWindowButton");

    public ProductPage(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    public void clickAddToCart(){
        WebElement addToCart = wait.until(ExpectedConditions.visibilityOfElementLocated(clickAddButton));
        addToCart.sendKeys(Keys.ARROW_DOWN);
        addToCart.click();
    }

    public void waitForProductAddedToast() throws InterruptedException {
        Thread.sleep(5000);
    }

    public void closeOpenedWindow(){
        WebElement cancelButton = wait.until(ExpectedConditions.elementToBeClickable(closeWindowButton));
        cancelButton.click();
    }

}
