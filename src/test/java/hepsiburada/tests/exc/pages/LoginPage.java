package hepsiburada.tests.exc.pages;

import hepsiburada.tests.exc.locator.Locator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private String userMail = System.getenv("USER_MAIL");
    private String userPassword = System.getenv("USER_PASSWORD");

    private By myAccountButton = Locator.get("LoginPage", "myAccountButton");
    private By loginButton = Locator.get("LoginPage", "loginButton");
    private By emailInput = Locator.get("LoginPage", "emailInput");
    private By passwordInput = Locator.get("LoginPage", "passwordInput");
    private By loginSubmitButton = Locator.get("LoginPage", "loginSubmitButton");

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    public void clickMyAccountButton(){
        WebElement clickAccountButton = wait.until(ExpectedConditions.elementToBeClickable(myAccountButton));
        clickAccountButton.click();
    }

    public void clickLoginButtonInMainPage(){
        WebElement loginButtonInMainPage = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButtonInMainPage.click();
    }

    public void userEmail(){
        WebElement loginEmail = wait.until(ExpectedConditions.elementToBeClickable(emailInput));
        loginEmail.sendKeys(userMail);
    }

    public void userPassword(){
        WebElement loginPassword = wait.until(ExpectedConditions.elementToBeClickable(passwordInput));
        loginPassword.sendKeys(userPassword);
    }

    public void clickLoginButton(){
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(loginSubmitButton));
        loginButton.click();
    }

    public void verifyLogin(){
        WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(myAccountButton));
        WebElement accountText = account.findElement(By.tagName("a"));
        WebElement accountName = accountText.findElements(By.tagName("span")).get(1);
        String accountNameText = accountName.getText();
        System.out.println("Kullanıcı ismi: " + accountNameText);
    }

}
