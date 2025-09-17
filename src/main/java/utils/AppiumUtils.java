package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class AppiumUtils {

    protected AppiumDriver driver;
    public AppiumDriverLocalService serverbuild;

    public AppiumUtils(AppiumDriver driver){
        this.driver = driver;
    }

    public double GetFormattedAmount(String amount, int index){
        double Amount = Double.parseDouble(amount.substring(index));
        return Amount;
    }

    public void waitForWebElement(WebElement ele){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.attributeToBe((ele),"text","Cart"));
    }

/*    public List<HashMap<String, String>> getJsonData() throws IOException {
        String jsonFileData = FileUtils.readFileToString(new File(System.getProperty("user.dir") + "\\src\\test\\testdata\\ecomm_td.json"));

        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(jsonFileData, new TypeReference<List<HashMap<String, String>>>() {
        });
        return data;
    }*/

    public List<HashMap<String, String>> getJsonData() throws IOException {
        File file = new File(System.getProperty("user.dir") + "\\src\\test\\testdata\\ecomm_td.json");
        String jsonFileData = FileUtils.readFileToString(file, StandardCharsets.UTF_8);

        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(jsonFileData, new TypeReference<List<HashMap<String, String>>>() {});
        return data;
    }


    public AppiumDriverLocalService servicebuildstart(String ipAddress, int port){
        serverbuild = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\lavis\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withArgument(() -> "--allow-insecure", "chromedriver_autodownload")
                .withIPAddress(ipAddress)
                .usingPort(port)
                .build();
        serverbuild.start();
        return serverbuild;
    }


}
