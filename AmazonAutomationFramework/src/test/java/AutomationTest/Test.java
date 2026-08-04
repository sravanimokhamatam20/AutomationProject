package AutomationTest;

import AutomationBase.Base;
import AutomationPages.AmazonHomePage;
import AutomationPages.CartPage;
import AutomationPages.SamsungProductDetailsPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class Test {
    WebDriver driver;
    AmazonHomePage homePage;
    SamsungProductDetailsPage productDetailsPage;
    CartPage cart;
    Base obj = new Base(driver);
    @BeforeSuite
    public void launchBrowser() {
        driver =  obj.browser();
        obj.maximize();
        obj.navigate("https://www.amazon.in/");
    }

    @org.testng.annotations.Test
    public void samsung() {

        homePage = new AmazonHomePage(driver);
        productDetailsPage = new SamsungProductDetailsPage(driver);
        cart = new CartPage(driver);
        homePage.searchAnItem("samsung s25 ultra 5g mobile Titanium Silverblue");
        homePage.clickMobileImage();
        obj.switchToNewWindow();
        productDetailsPage.mobileAddToCart();
        cart.mobileDetailsFromCart();
    }

    @AfterSuite
    public void quit() {
        obj.closeWindow();
    }
}
