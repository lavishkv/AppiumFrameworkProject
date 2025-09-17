package pageobjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.AndroidActions;

import java.util.List;

public class ProductCatalogue extends AndroidActions {

    AndroidDriver driver;

    public ProductCatalogue(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productName")
    private List<WebElement> productName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='ADD TO CART']")
    private List<WebElement> addCart;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productAddCart")
    private List<WebElement> productAddCart;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement cartButton;


    public void searchParticularProduct(String productName){
        ScrollIntoViewWhenItIsKnown(productName);
    }

    public int totalProductCount(){
        return productName.size();
    }

    public String getProductNameByIndex(int index){
         return productName.get(index).getText();
    }

    public void goToCartScreen(){
        cartButton.click();
    }

    public void clickAddCartIndexWiseFromTop(int index) {
        addCart.get(index).click();
    }

    public void clickAddCartIndexWise(int index) {
        productAddCart.get(index).click();
    }


}
