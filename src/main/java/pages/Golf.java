package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Golf {
    private WebDriver driver;

    private By products = By.xpath("//*[@id=\"SubMenu\"]/div/div[2]/nav/ul/li[1]");
    private By shopMLM2PRO = By.xpath("//*[@id=\"ProductsMenu\"]/div/div[1]/div/div[2]/div[2]/div[2]/div/div/a[2]");

    public Golf(WebDriver driver) {
        this.driver = driver;
    }

    public void clickProducts() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.elementToBeClickable(products)).click();
    }

    public void clickShopMLM2PRO() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.elementToBeClickable(shopMLM2PRO)).click();
    }
}
