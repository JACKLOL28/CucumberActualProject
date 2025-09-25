package StepDefinitions;

import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utils.TestContextSetup;
import org.openqa.selenium.chrome.ChromeDriver;

public class LandingPageSteps {

    TestContextSetup testContext;

    public LandingPageSteps(TestContextSetup context) {
        this.testContext = context;

    }

    @Given("User is on Greencard landing page")
    public void user_is_on_greencard_landing_page() {
        testContext.driver = new ChromeDriver();
        testContext.driver.manage().window().maximize();
        testContext.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
    }

    @When("user searches with short name {string} and extract the actual name of the product")
    public void user_searches_with_short_name_and_extract_the_actual_name_of_the_product(String shortName) throws InterruptedException {
        System.out.println(" Received shortName from feature file: " + shortName);
        LandingPage lp = testContext.pageObjectManager.getLandingpage();
        Thread.sleep(3000);
        lp.searchProductOnSearchBar(shortName);
        Thread.sleep(3000);
        String LandingproductName = lp.getProductName().split("-")[0].trim();
        System.out.println("Actual name of the product is: " + LandingproductName);

        testContext.LandingproductName= LandingproductName;
    }


}
