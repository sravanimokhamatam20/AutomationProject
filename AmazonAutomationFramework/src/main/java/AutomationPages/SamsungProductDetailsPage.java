package AutomationPages;

import AutomationBase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SamsungProductDetailsPage  extends Base {
    WebDriver driver;
    static String  model;
    static String priceOfProduct;
    public static By cart = By.xpath("(//input[@value='Add to cart'])[2]");
    public static By goToCart = By.linkText("Go to Cart");
    public static By mobileModel  = By.xpath("//*[@id='productTitle']");
//public static By price = By.xpath("//span[contains(text(),'Samsung Galaxy S24 Ultra')]/parent::h1/ancestor::div[@id='centerCol']//span[@class='a-price-whole']");
    public static By price = By.xpath("//*[contains(text(),'89,999')]/parent::span/ancestor::div[@id = 'apex_desktop']//span[@class='a-price-whole']");
    public void mobileAddToCart(){
        exception(() -> {
            model = waitForVisibilityOfElementLocated(mobileModel).getText();
            System.out.println("model" +"   "  + model);
            priceOfProduct = waitForVisibilityOfElementLocated(price).getText();
            System.out.println("Before price" + "   "  + priceOfProduct);
            WebElement addTOCart = waitForElementToBeClickable(cart);
            javaScriptEcexutor(addTOCart);
            waitForElementToBeClickable(goToCart).click();
        });

    }

    public SamsungProductDetailsPage (WebDriver driver){
        super(driver);
        this.driver = this.driver;
    }
}
