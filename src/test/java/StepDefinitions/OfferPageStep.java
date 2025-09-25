package StepDefinitions;

import PageObjects.LandingPage;
import PageObjects.Offerspage;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.TestContextSetup;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class OfferPageStep {

    TestContextSetup testContext;

    public OfferPageStep(TestContextSetup context) {
        this.testContext = context;
    }


    @When("user searches with same short name in offers page to check if product exists")
    public void user_searches_with_same_short_name_in_offers_page_to_check_if_product_exists() throws InterruptedException {
        LandingPage lp =testContext.pageObjectManager.getLandingpage();
        Thread.sleep(2000);
        lp.clickOnTopDeals();
        switchtoOffersPage();
        Offerspage op= testContext.pageObjectManager.getOfferspage();
        op.searchonOffersPage();
        Thread.sleep(2000);
        String OffersproductName =op.getProductNameOnOffersPage();
        System.out.println(OffersproductName);
        Assert.assertEquals(OffersproductName,testContext.LandingproductName);


    }

    public void switchtoOffersPage(){
        Set<String> list = testContext.driver.getWindowHandles();
        List<String> windowlist = new ArrayList(list);
        String parentId = windowlist.get(0);
        String childId = windowlist.get(1);
        testContext.driver.switchTo().window(childId);
    }
}