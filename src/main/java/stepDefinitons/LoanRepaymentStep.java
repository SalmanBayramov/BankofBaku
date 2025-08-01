package stepDefinitons;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoanRepaymentPage;

public class LoanRepaymentStep {

    LoanRepaymentPage page = new LoanRepaymentPage();

    @Given("the user is on the Credit Payment page")
    public void theUserIsOnTheCreditPaymentPage() {
        ExtentManager.getTest().log(Status.INFO, "the user is on the Credit Payment page");

    }

    @When("the user clicks on Credit Payment")
    public void user_clicks_on_credit_payment() {
        page.clickCredit();
        ExtentManager.getTest().log(Status.INFO, "the user is on the Credit Payment page");
    }

    @And("the user enters FIN {string}")
    public void user_enters_fin(String fin) {
        page.clickClientCode(fin);
        ExtentManager.getTest().log(Status.INFO, "the user enters FIN " + fin);
    }

    @And("the user enters birth date {string}")
    public void user_enters_birth_date(String birth_date) {
        page.clickClientName(birth_date);
        ExtentManager.getTest().log(Status.INFO, "the user enters birth date " + birth_date);
    }

    @And("the user clicks the Pay button")
    public void user_clicks_pay_button() {
        page.clickSubmit();
        ExtentManager.getTest().log(Status.INFO, "the user clicks the Pay button");
    }

    @Then("a payment failed message is displayed")
    public void payment_failed_message_displayed() {
     ExtentManager.getTest().log(Status.FAIL, "payment failed message is displayed");
    }
}