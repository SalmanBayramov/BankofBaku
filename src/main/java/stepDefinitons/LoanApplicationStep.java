package stepDefinitons;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoanApplicationPage;


public class LoanApplicationStep {

    LoanApplicationPage page = new LoanApplicationPage();

    @Given("the user is on the Bank of Baku homepage and navigates to the credit page")
    public void creditPage() {
        page.clickOnCredit();
        ExtentManager.getTest().log(Status.INFO, " the user is on the Bank of Baku homepage and navigates to the credit page");
    }

    @When("The user clicks the Apply button.")
    public void applyButton() {
        page.clickOnLoan();
        ExtentManager.getTest().log(Status.INFO, " the user is on the Apply button");

    }

    @When("The user reviews the terms and conditions.")
    public void agreement() {
        page.termsReview();
        ExtentManager.getTest().log(Status.INFO, "The user reviews the terms and conditions.");
    }

    @And("The user selects a loan amount {string}")
    public void selectLoanAmount(String amount) {
        page.loanAmount(amount);
        ExtentManager.getTest().log(Status.INFO, "The user selects a loan amount ");
    }

    @And("The user selects the term {string}")
    public void selectTerm(String term) {
        page.selectTerms(term);
        ExtentManager.getTest().log(Status.INFO, "The user selects the term ");

    }

    @And("The user clicks to apply")
    public void clickApplyButton() {
        page.appliesForLoan();
        ExtentManager.getTest().log(Status.INFO, "The user clicks to apply");

    }

    @And("The user enters the phone number {string}")
    public void enterPhoneNumber(String number) {
        page.mobilClick(number);
        ExtentManager.getTest().log(Status.INFO, "The user enters the phone number ");
    }

    @And("The user enters the FIN {string}")
    public void enterFin(String fin) {
        page.finClick(fin);
        ExtentManager.getTest().log(Status.INFO, "The user enters the FIN ");
    }

    @And("When the user applies for a loan with {string}")
    public void userCeriya(String personal_details) {
        page.seriyaClick(personal_details);
        ExtentManager.getTest().log(Status.INFO, "When the user applies for a loan with personal_details");
    }

    @And("The user clicks Müraciət et")
    public void apply() {
        page.submit();
        ExtentManager.getTest().log(Status.INFO, "The user clicks Müraciət et");
    }

    @Then("A success confirmation message is displayed")
    public void successfulApplication() {
        ExtentManager.getTest().log(Status.INFO, "A success confirmation message is displayed");
    }
}
