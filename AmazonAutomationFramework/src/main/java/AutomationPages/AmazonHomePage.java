package AutomationPages;

import AutomationBase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonHomePage  extends Base{
    WebDriver driver;
    Base obj = new Base(driver);
    WebDriverWait wait;
    public static By search = By.xpath("//input[@id='twotabsearchtextbox']");
    public static By searchSubmit = By.id("nav-search-submit-button");
    public static By mobileImage = By.className("s-image");
    public void searchAnItem(String itemName){
//        driver.findElement(search).sendKeys(itemName);
//        driver.findElement(searchSubmit).click();
        exception(() -> {
            waitForVisibilityOfElementLocated(search).sendKeys(itemName);
            waitForVisibilityOfElementLocated(searchSubmit).click();
        });
    }

    public AmazonHomePage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }
    public void clickMobileImage() {
        driver.findElement(mobileImage).click();
    }
}
