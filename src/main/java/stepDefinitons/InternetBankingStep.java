package stepDefinitons;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.InternetBankingPage;

public class InternetBankingStep {


    InternetBankingPage bankingPage = new InternetBankingPage();


    @Given("The user opens the bank's main page")
    public void user_is_on_live_chat_page() {

        ExtentManager.getTest().log(Status.INFO, "The user opens the bank's main page");
    }

    @When("The user clicks on the Internet Banking section")
    public void user_opens_chat_window() {
        bankingPage.clickBanking();
        ExtentManager.getTest().log(Status.INFO, "The user clicks on the Internet Banking section");
    }

    @And("The user enters {string} as the customer code")
    public void user_chatsend_mesaj(String fin) {
        bankingPage.sendFinCode(fin);
        ExtentManager.getTest().log(Status.INFO, "the user chatSend message ");
    }

    @And("The user enters {string} as the password")
    public void user_password(String password) {
        bankingPage.clickpassword(password);
        ExtentManager.getTest().log(Status.INFO, "the user enters password as the password");
    }

    @And("The user enables the Remember Account option")
    public void user_enables_remember_account() {
        bankingPage.rememberMe();
        ExtentManager.getTest().log(Status.INFO, "the user enables the Remember Account option");
    }

    @And("The user clicks the Login button")
    public void user_login_button() {
        bankingPage.submitClick();
        ExtentManager.getTest().log(Status.INFO, "the user clicks the Login button");
    }

    @Then("The user is redirected to the homepage")
    public void user_redirect_to_homepage() {
        ExtentManager.getTest().log(Status.INFO, "the user is redirected to the homepage");

    }
}


