package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ProductMLM2PRO {
    private WebDriver driver;

    private String title = "Rapsodo® MLM2PRO Mobile Launch Monitor + Golf Simulator";

    private By products = By.xpath("//*[@id=\"SubMenu\"]/div/div[2]/nav/ul/li[1]");
    private By shopMLM2PRO = By.xpath("//*[@id=\"ProductsMenu\"]/div/div[1]/div/div[2]/div[2]/div[2]/div/div/a[2]");
    private By price = By.xpath("//*[@id=\"shopify-section-template--25726018355571__product_details_page_ajN9Mr\"]/section/div[1]/div[2]/div/span");
    private By addToChart = By.xpath("//*[@id=\"AddToCartForm-7779427188885\"]/button");

    public ProductMLM2PRO(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyTitle() {
        Assert.assertEquals(driver.getTitle(), title, "Current Page Title is wrong");
    }
    public float getPrice() {
        String priceStr = driver.findElement(price).getText().replaceAll(",", "");
        float price = priceStr.charAt(0) == '$' ? Float.parseFloat(priceStr.substring(1)) : Float.parseFloat(priceStr);
        return price;
    }

    public void clickAddToChart() {
        driver.findElement(addToChart).click();
    }
}