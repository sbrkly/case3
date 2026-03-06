package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Cart;
import pages.Golf;
import pages.HomePage;
import pages.ProductMLM2PRO;

public class Case3Test extends BaseTest {

    @Test
    public void case3() {

        /*
             Case-3 Rapsodo.com - Adding Product To The Cart
         */

        HomePage homepage = new HomePage(driver);
        Cart cart = new Cart(driver);
        Golf golf = new Golf(driver);
        ProductMLM2PRO productMLM2PRO = new ProductMLM2PRO(driver);

        /*
             1- The user goes to the "https://rapsodo.com" address and
             verifies that they went to this address.
         */
        homepage.verifyPage();

        /*
             2- The user clicks on the “Cart” icon at the top right area.
             The user verifies that shopping cart empty at that moment.
         */
        homepage.clickCart();
        cart.verifyCartEmpty();

        /*
             3.- The user clicks on the "Golf" button and chooses the
             "Mobile Launch Monitor (MLM)" via “Products” button.
             Press “Shop MLM” button . The user asserts / verifies that
             the page's title is " Mobile Launch Monitor (MLM)".
             Select “MOBILE LAUNCH MONITOR” from the right side of the website.
         */
        homepage.clickGolfButton();
        golf.clickProducts();
        golf.clickShopMLM2PRO();
        productMLM2PRO.verifyTitle();
        float priceMLM2PRO = productMLM2PRO.getPrice();

        /*
             4- The user clicks on the "ADD TO CHART" button
             Verifies that the user redirected to the chart screen.
             Verify the price of the Mobile Launch Monitor (MLM) is
             the same with Mobile Launch Monitor (MLM) screen
         */
        productMLM2PRO.clickAddToChart();
        cart.verifyPage();
        float totalPrice = cart.getTotalPrice();
        Assert.assertEquals(totalPrice, priceMLM2PRO, "Total Price is wrong");

        /*
             5- The user increases quantity ( quantity = 2 ) of product on the "cart".
             The user verifies that there are two items in their "My Chart" part and
             that it costs $xx.xxx.00.
         */
        cart.increaseAmountByOne();
        totalPrice = cart.getTotalPrice();
        Assert.assertEquals(totalPrice, priceMLM2PRO * 2, "Total Price is wrong");
    }
}
