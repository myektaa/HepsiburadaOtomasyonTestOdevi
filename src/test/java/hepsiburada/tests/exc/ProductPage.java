package hepsiburada.tests.exc;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By clickAddButton = By.cssSelector("button[data-test-id='addToCart']");
    private By closeWindowButton = By.className("checkoutui-Modal-iHhyy79iR28NvF33vKJb");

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
