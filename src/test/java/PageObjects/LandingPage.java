package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
    WebDriver driver;

    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By searchBar = By.xpath("//input[@type='search']");
    By productName = By.xpath("//h4[@class='product-name']");
    By topDealsbuton= By.linkText("Top Deals");

    // Actions
    public void searchProductOnSearchBar(String name) {
            driver.findElement(searchBar).sendKeys(name);
    }

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    public void clickOnTopDeals(){
        driver.findElement(topDealsbuton).click();

    }
}
