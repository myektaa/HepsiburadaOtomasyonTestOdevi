package hepsiburada.tests.exc.pages;

import hepsiburada.tests.exc.locator.Locator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CartPage {

    private String myCartPageUrl = System.getenv("MY_CART_PAGE_URL");

    private WebDriver driver;
    private WebDriverWait wait;

    private By addCartButton = Locator.get("CartPage", "addCartButton");
    private By verifyCartProduct = Locator.get("CartPage", "verifyCartProduct");

    public CartPage(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    public void clickMyCart(){
        WebElement myCartButton = wait.until(ExpectedConditions.elementToBeClickable(addCartButton));
        myCartButton.click();
    }

    public void verifyCartPage(){
        wait.until(ExpectedConditions.urlMatches(myCartPageUrl));
        Assert.assertEquals(driver.getCurrentUrl(), myCartPageUrl, "Beklenen sayfa açılmadı.");
    }

    public void verifyProductDetails(String selectedProductName){
        WebElement cartProduct = wait.until(ExpectedConditions.elementToBeClickable(verifyCartProduct));
        WebElement productLink = cartProduct.findElement(By.tagName("a"));
        String cartProductDetails = productLink.getText();
        System.out.println("Sepetteki ürün adı: " + cartProductDetails);

        if(cartProductDetails.equals(selectedProductName)){
            System.out.println("Ürünler doğru eşleşti!");
        } else {
            System.out.println("Seçilen ürünler eşleşmedi!");
        }

        Assert.assertEquals(selectedProductName,cartProductDetails, "Ürün bilgileri doğru eşleşmedi");
    }

}
