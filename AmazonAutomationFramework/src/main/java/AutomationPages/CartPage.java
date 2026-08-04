package AutomationPages;

import AutomationBase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static AutomationPages.SamsungProductDetailsPage.model;
import static AutomationPages.SamsungProductDetailsPage.priceOfProduct;

public class CartPage extends Base {
    WebDriver driver;
    static String actualPrice;
    static String cartModel;
    public static By mobileModelFromCart = By.xpath("//*[@class='sc-item-product-title-cont']");
    public static By price1 = By.xpath("//*[@class='a-price a-text-price sc-product-price sc-white-space-nowrap a-size-medium']//following-sibling::span");
    public CartPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }
    public void mobileDetailsFromCart(){
        exception(() ->{
            cartModel = waitForVisibilityOfElementLocated(mobileModelFromCart).getText();
            System.out.println("cartModel " + "  "  + cartModel);
            String priceFromCart = waitForVisibilityOfElementLocated(price1).getText();
            System.out.println("priceFromCart" + "  "  + priceFromCart);
            actualPrice = priceFromCart.replace("₹", "")
                    .replace(".00", "")
                    .trim();
            System.out.println("After price " + " = "  +  actualPrice);
            compareText(model , cartModel);
            compareText(priceOfProduct , actualPrice);
//        driver.findElement(mobileModelFromCart).getText();
//        driver.findElement(price1).getText();
//            compareText(model , cartModel);
        });

    }
}
