import org.testng.annotations.Test;
import pageobjects.FormPage;
import pageobjects.ProductCatalogue;

public class EcommerceApp3 extends BaseTest {
    @Test
    public void AddingInCart() throws InterruptedException {

        FormPage formPage = new FormPage(driver);
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);

        Thread.sleep(3000);
        formPage.setCountry("Australia");
        formPage.setNameField("Palak");
        formPage.selectGender("Female");
        formPage.clickLetShop();
        Thread.sleep(3000);

        productCatalogue.searchParticularProduct("Air Jordan 9 Retro");
        int productCount = productCatalogue.totalProductCount();
        System.out.println(productCount);

        for (int i = 0; i < productCount; i++) {
            String productName = productCatalogue.getProductNameByIndex(i);
            System.out.println("ProductName: " + productName);

            if (productName.equalsIgnoreCase("Air Jordan 9 Retro")) {
                productCatalogue.clickAddCartIndexWise(i);
            }
        }

        productCatalogue.goToCartScreen();
        Thread.sleep(3000);


    }
}
