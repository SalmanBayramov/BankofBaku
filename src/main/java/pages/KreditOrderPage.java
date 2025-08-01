package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class KreditOrderPage extends BasePage {

    public KreditOrderPage() {
    }

    @FindBy(xpath = "/html/body/bob-root/bob-main-layout/lib-layout/header/div[2]/div[1]/ul/li[2]/a")
    private WebElement click;

    @FindBy(xpath = "(//a[normalize-space(text())='Kredit Kartları'])[1]")
    private WebElement card_order;

    @FindBy(xpath = "//a[normalize-space(text())='Müraciət et' and contains(@href,'158')]")
    private WebElement getCard_order;


    @FindBy(xpath = "//input[@formcontrolname='phone' and @type='tel']")
    private WebElement selectPhoneNumber;

    @FindBy(xpath = "//input[@formcontrolname='pin' and @type='text']")
    private WebElement selectFin;

    @FindBy(xpath = "//input[@formcontrolname='seriaId' and @type='text']")
    private WebElement selectceriyaNumber;

    @FindBy(xpath = "//*[contains(text(), 'Məlumatlarımın doğruluğunu təsdiq edir')]")
    private WebElement clickElement;


    @FindBy(xpath = "//button[normalize-space(text())='Müraciət et' and @type='submit' and contains(@class,'disabled')]")
    private WebElement submitElement;


    public void click_on_card_order() {
        Actions actions = new Actions(driver);
        actions.moveToElement(click).perform();
        waitAndClick(card_order);
        scrollToElement(getCard_order);
        waitOneSeconds();
        getCard_order.click();


    }

    public void cardInformation(String phone) {
        switchToNewTabAndCloseOriginal();
        waitAndClick(selectPhoneNumber);
        selectPhoneNumber.sendKeys(phone);


    }

    public void cardInformation1(String fin_code) {
        waitAndClick(selectFin);
        selectFin.sendKeys(fin_code);


    }

    public void cardInformation2(String ceriyaNumber) {
        waitAndClick(selectceriyaNumber);
        selectceriyaNumber.sendKeys(ceriyaNumber);
        scrollToElement(clickElement);


    }

    public void submit() {
        scrollToElement(submitElement);
        submitElement.click();
        switchToNewTabAndCloseOriginal();
        goToHomePage();


    }

}
