package hepsiburada.tests.exc.pages;

import hepsiburada.tests.exc.locator.Locator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelectProductPage {

    private String selectedProductName;

    private WebDriver driver;
    private WebDriverWait wait;

    private By clickItem = Locator.get("SelectProductPage", "clickItem");

    public SelectProductPage(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    public void clickSecondRowFirstProduct(){
        WebElement pickItem = wait.until(ExpectedConditions.elementToBeClickable(clickItem));
        WebElement productLink = pickItem.findElement(By.tagName("a"));
        selectedProductName = productLink.getAttribute("title");
        System.out.println("Ürün adı: " + selectedProductName);
        pickItem.click();
    }


    public void verifyProductPage(){
        wait.until(driver2 -> driver2.getWindowHandles().size() > 1);

        String currentWindow = driver.getWindowHandle();

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(currentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    public String getSelectedProductName() {
        return selectedProductName;
    }

}
