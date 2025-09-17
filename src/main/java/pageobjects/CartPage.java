package pageobjects;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.AndroidActions;

import java.util.List;

public class CartPage extends AndroidActions {

    AndroidDriver driver;

    public CartPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
    private List<WebElement> productPrice;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement totalAmountInCart;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
    private WebElement termsAndConditions;

    @AndroidFindBy(id = "android:id/button1")
    private WebElement button1;

    @AndroidFindBy(className = "android.widget.CheckBox")
    private WebElement checkbox;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
    private WebElement proceedBtn;

    public int productSizeInCart(){
        return productPrice.size();
    }

    public String getProductPrizeByIndex(int i){
        return productPrice.get(i).getText();
    }

    public double getCartFormattedAmount(String str, int i){
        return GetFormattedAmount(str, i);
    }

    public double getCartTotalFormattedAmount(){
        String totalProductAmount = totalAmountInCart.getText();
        double totalCartAmount = GetFormattedAmount(totalProductAmount, 2);
        return totalCartAmount;
    }

    public double getProductCalculatedSum(){
        int productAvailableInCart = productPrice.size();
        double totalSum = 0;
        for (int i=0;i<productAvailableInCart;i++){
            String cartProductPrice = productPrice.get(i).getText();
            double actualPrice = GetFormattedAmount(cartProductPrice,1);
            totalSum = totalSum + actualPrice;
        }
        return totalSum;
    }

    public String getTotalAmountInCart(){
        return totalAmountInCart.getText();
    }

    public void longPressTerms(){
        LongPressAction(termsAndConditions);
    }

    public void button1click(){
        button1.click();
    }

    public void checkboxclick(){
        checkbox.click();
    }

    public void proceedBtnclick(){
        proceedBtn.click();
    }

    public void submitOrder(){
        LongPressAction(termsAndConditions);
        button1.click();
        checkbox.click();
        proceedBtn.click();
    }

}
