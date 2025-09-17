import org.testng.Assert;
import org.testng.annotations.Test;

public class EcommerceApp6 extends BaseTest {

    @Test
    public void GetFormattedSumAmount() throws InterruptedException {

        Thread.sleep(3000);
        formPage.setCountry("Australia");
        formPage.setNameField("Palak");
        formPage.selectGender("Female");
        formPage.clickLetShop();

        Thread.sleep(3000);
        productCatalogue.clickAddCartIndexWiseFromTop(0);
        Thread.sleep(2000);
        productCatalogue.clickAddCartIndexWiseFromTop(0);
        productCatalogue.goToCartScreen();
        Thread.sleep(3000);

/*
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.attributeToBe(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));
*/

        int productAvailableInCart = cartPage.productSizeInCart();
        System.out.println("productAvailableInCart: " + productAvailableInCart);

        double totalSum = cartPage.getProductCalculatedSum();
        double totalProductCartAmount = cartPage.getCartTotalFormattedAmount();
        Assert.assertEquals(totalSum, totalProductCartAmount);
    }
}
