package hepsiburada.tests.exc.pages;

import hepsiburada.tests.exc.locator.Locator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By clickAddButton = Locator.get("ProductPage", "clickAddButton");
    private By closeWindowButton = Locator.get("ProductPage", "closeWindowButton");
    private By toastMessage = Locator.get("ProductPage", "toastMessage");
    private By toastMessageTitle = Locator.get("ProductPage", "toastMessageTitle");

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
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage));

        WebElement toastTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessageTitle));

        String actualToastTitle = toastTitle.getText();
        String expectedToastTitle = "Ürün sepetinizde";

        System.out.println("Beklenen: " + expectedToastTitle);
        System.out.println("Gerçekleşen: " + actualToastTitle);

        Assert.assertEquals(actualToastTitle, expectedToastTitle, "Ürün sepete başarıyla eklendi!");
    }

    public void closeOpenedWindow(){
        WebElement cancelButton = wait.until(ExpectedConditions.elementToBeClickable(closeWindowButton));
        cancelButton.click();
    }

}
