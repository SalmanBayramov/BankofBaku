package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class LoanApplicationPage extends BasePage {

    public LoanApplicationPage() {
    }

    @FindBy(xpath = "/html/body/bob-root/bob-main-layout/lib-layout/header/div[2]/div[1]/ul/li[2]/a")
    private WebElement credit;

    @FindBy(xpath = "(//a[contains(@href,'nagd-pul-krediti')])[1]")
    private WebElement creditClick;

    @FindBy(xpath = "//a[normalize-space(text())='Müraciət et' and contains(@href, 'kredit.bankofbaku.com/az/133')]")
    private WebElement click;

    @FindBy(xpath = "//a[contains(@class, 'more__detail__link')]")
    private WebElement terms;

    @FindBy(xpath = "//input[@type='range' and contains(@class, 'money')]")
    private WebElement loan;

    @FindBy(xpath = "//input[@type='range' and contains(@class, 'month')]")
    private WebElement selectsTerm;

    @FindBy(xpath = "//a[contains(@class, 'link-to-apply') and normalize-space(text())='Müraciət et']")
    private WebElement appliesForLoan;

    @FindBy(xpath = "//input[@formcontrolname='phone' and @type='tel']")
    private WebElement mobilClick;

    @FindBy(xpath = "//input[@formcontrolname='pin' and @type='text']")
    private WebElement fins;

    @FindBy(xpath = "//input[@formcontrolname='seriaId']")
    private WebElement seriyaClick;

    @FindBy(xpath = "//button[@type='submit' and contains(text(),'Müraciət et')]")
    private WebElement submit;


    public void clickOnCredit() {
        Actions action = new Actions(driver);
        action.moveToElement(credit).perform();
        creditClick.click();
    }

    public void clickOnLoan() {
        scrollToElement(click);
        waitOneSeconds();
        waitAndClick(click);
        switchToNewTabAndCloseOriginal();
    }

    public void termsReview() {
        scrollToElement(terms);
        terms.click();
    }

    public void loanAmount(String amount) {
        js.executeScript("window.scrollBy(0, 700);");
        scrollToElement(loan);
        loan.click();
        loan.sendKeys(amount);

    }
    public void selectTerms(String term) {
    selectsTerm.click();
    waitOneSeconds();
    selectsTerm.sendKeys(term);
    }

    public void appliesForLoan() {
     appliesForLoan.click();

    }
    public void mobilClick(String number) {
      switchToNewTabAndCloseOriginal();
      scrollToElement(mobilClick);
      mobilClick.click();
      mobilClick.sendKeys(number);
    }

    public void finClick(String fin){
     scrollToElement(fins);
     fins.click();
     fins.sendKeys(fin);
    }
    public void seriyaClick(String personal_details) {
        scrollToElement(seriyaClick);
        seriyaClick.click();
        seriyaClick.sendKeys(personal_details);
    }

    public void submit() {
      scrollToElement(submit);
      submit.click();
      goToHomePage();
    }

}

