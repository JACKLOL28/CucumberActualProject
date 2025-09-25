package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Offerspage {
    WebDriver driver;
    public Offerspage(WebDriver driver){
        this.driver= driver;
    }

    //Declare the locators here

    By searchfield= By.id("search-field");
    By getProductNameOnOfferspage= By.xpath("//table//td[1]");

    //Actions

    public void searchonOffersPage(){
        driver.findElement(searchfield).sendKeys("tom");
    }

    public String getProductNameOnOffersPage(){
        return driver.findElement(getProductNameOnOfferspage).getText();
    }
}
