package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoanRepaymentPage extends BasePage {

    public LoanRepaymentPage() {


    }

    @FindBy(xpath = "//a[contains(@class,'bg-top-loan')]")
    private WebElement credit;

    @FindBy(id = "client_code")
    private WebElement clientCode;


    @FindBy(xpath = "//input[@id='birth_date']")
    private WebElement clientName;

    @FindBy(xpath = "//*[@id=\"form\"]/button")
    private WebElement submit;

    public void clickCredit() {
        credit.click();
        switchToNewTabAndCloseOriginal();
    }

    public void clickClientCode(String fin) {
        waitAndClick(clientCode);
        clientCode.sendKeys(fin);
        waitOneSeconds();

    }

    public void clickClientName(String birth_date) {
        clientName.click();
        clientName.clear();
        clientName.sendKeys(birth_date);
        waitOneSeconds();
    }

    public void clickSubmit() {
        submit.click();
        waitOneSeconds();
        goToHomePage();
    }
}

