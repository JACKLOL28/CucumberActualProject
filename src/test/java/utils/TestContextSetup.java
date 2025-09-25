package utils;

import PageObjects.PageObjectManager;
import org.openqa.selenium.WebDriver;

public class TestContextSetup {

    public WebDriver driver;
    public String LandingproductName;
    public PageObjectManager pageObjectManager;

    public TestContextSetup(){
        pageObjectManager = new PageObjectManager(driver);
    }
}
