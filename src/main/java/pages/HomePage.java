package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import static utils.Constants.URL;


public class HomePage {
    private WebDriver driver;

    private String title = "Rapsodo® - Sports Performance & Analytics Technology";

    private By cartIcon = By.xpath("//*[@id=\"MainMenu\"]/div/div[3]/div[2]/div[1]/a[2]");
    private By golfButton = By.xpath("//*[@id=\"MainMenu\"]/div/div[2]/nav/ul/li[1]/a");
    private By cookieDismiss = By.id("ba-cookie-dismiss");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(cookieDismiss)).click();
        Assert.assertEquals(driver.getCurrentUrl(), URL, "Current Page URL is wrong");
        Assert.assertEquals(driver.getTitle(), title, "Current Page Title is wrong");
    }

    public void clickCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public void clickGolfButton() {
        driver.findElement(golfButton).click();
    }
}
