package config;

import com.aventstack.extentreports.Status;
import io.cucumber.java.*;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private static String currentFeature = "";
    private WebDriver driver;

    @Before
    public void beforeScenario(Scenario scenario) {
        driver = DriverManager.getChromeDriver();  // burada driver işə düşür
        driver.manage().window().maximize();

        // Report üçün
        String rawFeatureName = scenario.getUri().toString();
        String[] parts = rawFeatureName.split("/");
        String featureFileName = parts[parts.length - 1];
        String featureName = featureFileName.split("\\.")[0];

        if (!currentFeature.equals(featureName)) {
            ExtentManager.createParentTest(featureName);
            currentFeature = featureName;
        }

        ExtentManager.createTest(scenario.getName());
        ExtentManager.getTest().log(Status.INFO, "Scenario başladı: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            ExtentManager.getTest().log(Status.FAIL, "Scenario FAILED: " + scenario.getName());
        } else {
            ExtentManager.getTest().log(Status.PASS, "Scenario PASSED: " + scenario.getName());
        }
        ExtentManager.flushReports();


    }
}
