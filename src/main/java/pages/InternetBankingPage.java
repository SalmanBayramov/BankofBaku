package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InternetBankingPage extends BasePage {

    public InternetBankingPage() {

    }

    @FindBy(xpath = "//a[contains(@class, 'e-bank') and contains(text(), 'İnternet bankçılıq')]")
    private WebElement click;

    @FindBy(xpath = "//input[@id='client-code']")
    private WebElement finCode;

    @FindBy(xpath = "//input[@id='client-pass']")
    private WebElement passwordClick;

    @FindBy(xpath = "//input[@id='remeberMe']")
    private WebElement rememberMeClick;

    @FindBy(xpath = "//button[@id='sendBtnLoginEl']")
    private WebElement loginButton;

    public void clickBanking() {
        waitAndClick(click);
        switchToNewTabAndCloseOriginal();

    }

    public void sendFinCode(String fin) {
        waitAndClick(finCode);
        finCode.sendKeys(fin);


    }

    public void clickpassword(String password) {
        waitAndClick(passwordClick);
        passwordClick.sendKeys(password);

    }

    public void rememberMe() {
        rememberMeClick.click();

    }

    public void submitClick() {
        loginButton.click();
        waitOneSeconds();
        goToHomePage();
        closeBrowser();
    }


}
