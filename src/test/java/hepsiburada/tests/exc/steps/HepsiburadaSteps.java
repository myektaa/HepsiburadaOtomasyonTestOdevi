package hepsiburada.tests.exc.steps;

import com.thoughtworks.gauge.Step;
import hepsiburada.tests.exc.base.BaseTest;
import hepsiburada.tests.exc.pages.*;

public class HepsiburadaSteps extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private SearchResultPage searchResultPage;
    private SelectProductPage selectProductPage;
    private ProductPage productPage;
    private CartPage cartPage;

    private String selectedProductName;

    @Step("Hepsiburada adresine git")
    public void openHomePage() {
        chromeOptions();

        homePage = new HomePage(driver,wait);
        loginPage = new LoginPage(driver,wait);
        searchResultPage = new SearchResultPage(driver,wait);
        selectProductPage = new SelectProductPage(driver,wait);
        productPage = new ProductPage(driver,wait);
        cartPage = new CartPage(driver,wait);

        homePage.openHomePage();
    }

    @Step("Ana sayfanın yüklendiğini doğrula")
    public void verifyHomePage() {
        homePage.verifyHomePage();
    }

    @Step("Sağ üst köşedeki Giriş Yap butonuna tıkla")
    public void clickMyAccountButton() {
        loginPage.clickMyAccountButton();
        loginPage.clickLoginButtonInMainPage();
    }

    @Step("E-posta / Telefon alanına geçerli kullanıcı adını gir")
    public void enterUserEmail() {
        loginPage.userEmail();
    }

    @Step("Şifre alanına geçerli şifreyi gir")
    public void enterUserPassword() {
        loginPage.userPassword();
    }

    @Step("Giriş Yap butonuna tıkla")
    public void clickLoginButton() {
        loginPage.clickLoginButton();
    }

    @Step("Giriş işlemini doğrula")
    public void verifyLogin() {
        loginPage.verifyLogin();
    }

    @Step("Arama kutusunu seç")
    public void selectSearchBox() {
        searchResultPage.selectSearchBox();
    }

    @Step("Arama kutusuna bilgisayar yaz ve arat")
    public void searchComputer() {
        searchResultPage.enterSearchText();
    }

    @Step("Arama sonuç sayfasının yüklendiğini ve ürün listesinin görünür olduğunu doğrula")
    public void verifySearchResults() {
        searchResultPage.verifySearchResults();
    }

    @Step("Liste/grid view kontrolü")
    public void verifyGridView() {
        searchResultPage.gridViewControl();
    }

    @Step("2. satırdaki 1. ürünün bağlantısına tıkla")
    public void clickSecondRowFirstProduct() {
        selectProductPage.clickSecondRowFirstProduct();
        selectedProductName = selectProductPage.getSelectedProductName();
    }

    @Step("Seçilen ürünün detay sayfasına yönlendirildiğini doğrula")
    public void verifyProductPage() {
        selectProductPage.verifyProductPage();
    }

    @Step("Ürün detay sayfasındaki Sepete Ekle butonuna tıkla")
    public void clickAddToCart() {
        productPage.clickAddToCart();
    }


    @Step("Ürün sepete eklendi onay / toast mesajını bekle")
    public void waitForProductAddedToast() throws InterruptedException {
        productPage.waitForProductAddedToast();
    }

    @Step("Açılan pencereyi kapat")
    public void closeOpenedWindow() {
        productPage.closeOpenedWindow();
    }

    @Step("Header bölümündeki Sepetim ikonuna tıkla")
    public void clickMyCart() {
        cartPage.clickMyCart();
    }

    @Step("Sepet sayfasının açıldığını doğrula")
    public void verifyCartPage() {
        cartPage.verifyCartPage();
    }

    @Step("Eklenen ürünün adının ve detaylarının sepette görünür olduğunu doğrula")
    public void verifyProductDetails() {
        cartPage.verifyProductDetails(selectedProductName);
    }

}
