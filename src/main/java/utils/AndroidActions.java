package utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Map;

public class AndroidActions extends AppiumUtils{

    AndroidDriver driver;

    public AndroidActions(AndroidDriver driver){
        super(driver);
        this.driver = driver;
    }

    public void LongPressAction(WebElement ele) {
        driver.executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "duration", 2000));
    }

    public void ScrollIntoViewWhenItIsKnown(String ele) {
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + ele + "\"));"));
    }

    public void ScrollIntoViewWhenItIsUnknown() {
        boolean canScrollMore;
        do {
            canScrollMore = (Boolean) driver.executeScript("mobile: scrollGesture", Map.of("left", 100, "top", 100, "width", 800, "height", 1200, "direction", "down", "percent", 0.85));
        } while (canScrollMore);
    }

    public void SwipeAction(WebElement ele, String direction) {
        driver.executeScript("mobile: swipeGesture", ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId() , "direction", direction, "percent", 0.75));
    }

    public void DragAndDropGesture(WebElement ele, int x, int y){
        driver.executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) ele).getId(),
                "endX", x,
                "endY", y
        ));
    }

}
