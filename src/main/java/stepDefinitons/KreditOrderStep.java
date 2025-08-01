package stepDefinitons;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.KreditOrderPage;


public class KreditOrderStep {

    private static final Logger log = LoggerFactory.getLogger(KreditOrderStep.class);
    public KreditOrderPage page;

    public KreditOrderStep() {
        page = new KreditOrderPage();
    }

    @Given("the user is on the Bank of Baku website")
    public void website() {
        String firstPage = "https://bankofbaku.com/az";
        page.driver.get(firstPage);
        page.driver.manage().window().maximize();
        ExtentManager.getTest().log(Status.INFO, "the user is on the Bank of Baku website");
    }

    @When("the user selects the credit card and clicks on the Order button for credit")
    public void user_clicks_on_card() {
        page.click_on_card_order();
        ExtentManager.getTest().log(Status.INFO, "the user selects the credit card and clicks on the Order button for credit");

    }

    @And("the user enters the mobile number {string}")
    public void user_enters_fin_and_phone(String phone) {
        page.cardInformation(phone);
        ExtentManager.getTest().log(Status.INFO, "the user enters the mobile number phone");
    }
    @And("the user enters the FIN code {string}")
    public void user_enters_fin_code(String fin_code) {
     page.cardInformation1(fin_code);
     ExtentManager.getTest().log(Status.INFO,"the user enters the FIN code phone");


    }
    @And("the user verifies the identity with code {string}")
    public void user_ceriyaNumber(String ceriyaNumber) {
        page.cardInformation2(ceriyaNumber);
        ExtentManager.getTest().log(Status.INFO,"the user verifies the identity with code ceriya Number");
    }

    @And("the user submits the form")
    public void user_submits_the_form() {
        page.submit();
        ExtentManager.getTest().log(Status.INFO, "the user submits the form");

    }

    @Then("the Your order has been received message is displayed")
    public void your_order_has_been_received_message_is_displayed() {
        ExtentManager.getTest().log(Status.INFO, "the Your order has been received message is displayed");
    }

}
