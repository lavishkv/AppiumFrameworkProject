import org.testng.Assert;
import org.testng.annotations.Test;

public class EcommerceApp7 extends BaseTest {

    @Test
    public void PlaceOrder() throws InterruptedException {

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

        double totalSum = 0;

        for (int i = 0; i < productAvailableInCart; i++) {
            String cartProductPrice = cartPage.getProductPrizeByIndex(i);
            double actualPrice = cartPage.getCartFormattedAmount(cartProductPrice, 1);
            totalSum = totalSum + actualPrice;
        }

        String totalProductAmount = cartPage.getTotalAmountInCart();
        double totalProductCartAmount = cartPage.getCartFormattedAmount(totalProductAmount, 2);
        Assert.assertEquals(totalSum, totalProductCartAmount);

        cartPage.longPressTerms();
        cartPage.button1click();
        cartPage.checkboxclick();
        cartPage.proceedBtnclick();
        Thread.sleep(5000);

    }
}
