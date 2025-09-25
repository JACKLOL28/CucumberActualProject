package PageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
    public LandingPage landingPage;
    public Offerspage offerpage;
    WebDriver driver;

    public PageObjectManager(WebDriver driver){
        this.driver= driver;
    }


    public LandingPage getLandingpage(){
        landingPage= new LandingPage(driver);
         return landingPage;
    }

    public Offerspage getOfferspage(){
        offerpage = new Offerspage(driver);
        return offerpage;

    }
}
