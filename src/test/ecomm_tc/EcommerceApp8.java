import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class EcommerceApp8 extends BaseTest {

    @Test(dataProvider = "getData")
    public void PlaceOrder(String country, String name, String gender) throws InterruptedException {

        Thread.sleep(3000);
        formPage.setCountry(country);
        formPage.setNameField(name);
        formPage.selectGender(gender);
        formPage.clickLetShop();
        Thread.sleep(3000);

        productCatalogue.clickAddCartIndexWiseFromTop(0);
        Thread.sleep(2000);
        productCatalogue.clickAddCartIndexWiseFromTop(0);
        productCatalogue.goToCartScreen();
        Thread.sleep(3000);


        double totalSum = cartPage.getProductCalculatedSum();
        double totalProductCartAmount = cartPage.getCartTotalFormattedAmount();
        Assert.assertEquals(totalSum, totalProductCartAmount);

        cartPage.submitOrder();
        Thread.sleep(5000);

    }

/*    @AfterMethod
    public void returnToHome() throws InterruptedException {
        formPage.resetApp();
        Thread.sleep(6000);

        // Reinitialize page objects to avoid stale elements
        formPage = new FormPage(driver);
        productCatalogue = new ProductCatalogue(driver);
        cartPage = new CartPage(driver);

    }*/

    @DataProvider
    public Object[][] getData() {
        return new Object[][]{{"Australia", "Palak", "Female"}};
    }

}
