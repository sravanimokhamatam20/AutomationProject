package AutomationBase;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class Base {
    WebDriver driver;
    JavascriptExecutor js;
    WebDriverWait wait;

    public Base(WebDriver driver) {
        this.driver = driver;
    }

    public WebDriver browser() {
        driver = new ChromeDriver();
        return driver;
    }

    public void maximize() {
        driver.manage().window().maximize();
    }

    public void navigate(String url) {
        driver.navigate().to(url);
    }

    public void clickElement(By locator) {
        try {
            driver.findElement(locator).click();
        } catch (Exception e) {
            System.out.println("element not clickable");
        }
    }

    public void sendKeysElement(By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    public WebElement waitForVisibilityOfElementLocated(By locator) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementToBeClickable(By locator) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void switchToNewWindow() {

        String currentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(currentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public String getText(By locator) {
        return driver.findElement(locator).getText();
    }

    public void javaScriptEcexutor(WebElement element) {
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public void compareText(String actual, String expected) {
        if (actual.equals(expected)) {
            System.out.println("Both are equal");
        } else {
            System.out.println("Both are not equal");
        }
    }

    public void closeWindow() {
        driver.quit();
    }

    protected void exception(Runnable action) {
        try {
            action.run();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}