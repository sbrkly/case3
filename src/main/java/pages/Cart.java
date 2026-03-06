package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Cart {
    private WebDriver driver;

    private String url = "https://rapsodo.com/cart";
    private String title = "Your Shopping Cart – Rapsodo";

    private By cartHeader = By.xpath("//*[@id=\"shopify-section-template--15875117514901__main_cart_v2_MpmXH6\"]/div/header/h1");
    private By totalPrice = By.xpath("//*[@id=\"CartPageForm\"]/div/div[2]/div[8]/div[2]/strong");
    private By increaseAmount = By.xpath("//*[@id=\"CartPageForm\"]/div/div[1]/div/div[2]/div[2]/div/div[1]/button[2]");
    private By amount = By.xpath("//*[@id=\"CartPageForm\"]/div/div[2]/div[2]/span[2]");

    public Cart(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(cartHeader));
        Assert.assertEquals(driver.getCurrentUrl(), url, "Current Page URL is wrong");
        Assert.assertEquals(driver.getTitle(), title, "Current Page Title is wrong");
    }

    public void verifyCartEmpty() {
        Assert.assertEquals(driver.findElement(cartHeader).getText(), "YOUR CART IS EMPTY", "Cart is not empty");
    }

    public float getTotalPrice() {
        String priceStr = driver.findElement(totalPrice).getText().replaceAll(",", "");
        float price = priceStr.charAt(0) == '$' ? Float.parseFloat(priceStr.substring(1)) : Float.parseFloat(priceStr);
        return price;
    }

    public void increaseAmountByOne() {
        int amountBefore = Integer.parseInt(driver.findElement(amount).getText().split(" ")[0].substring(1));
        driver.findElement(increaseAmount).click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        int amountAfter = Integer.parseInt(driver.findElement(amount).getText().split(" ")[0].substring(1));
        Assert.assertEquals(amountAfter, amountBefore + 1, "Amount is not increased by 1");
    }
}
