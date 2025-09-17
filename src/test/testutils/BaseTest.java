import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pageobjects.CartPage;
import pageobjects.FormPage;
import pageobjects.ProductCatalogue;
import utils.AppiumUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest extends AppiumUtils{

    public AndroidDriver driver;
    public AppiumDriverLocalService serverbuild;

    protected FormPage formPage;
    protected ProductCatalogue productCatalogue;
    protected CartPage cartPage;

    public BaseTest()
    {
        super(null); // Temporarily pass null, will reassign later
    }

    @BeforeClass(alwaysRun = true)
    public void AppiumServerAndroidDriverStartConfig() throws IOException {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\resources\\data.properties");
        prop.load(fis);

        String ip = prop.getProperty("ipAddress");
        String port = prop.getProperty("port");

        serverbuild = servicebuildstart(ip,Integer.parseInt(port));
/*
        //Below server build lines is to eliminate starting server again and again manually through cmd before running any test.
        serverbuild = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\lavis\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withArgument(() -> "--allow-insecure", "chromedriver_autodownload")
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        serverbuild.start();
*/

        //Defining capabilities
        UiAutomator2Options options = new UiAutomator2Options();
        //for emulator
        options.setDeviceName(prop.getProperty("deviceName"));
        //for real device
        //options.setDeviceName("Android Device");
        //options.setApp("C:\\Users\\lavis\\IdeaProjects\\AppiumProject\\src\\test\\resources\\ApiDemos-debug.apk");
        options.setApp("C:\\Users\\lavis\\IdeaProjects\\AppiumProject\\src\\test\\resources\\General-Store.apk");
        options.setCapability("chromedriver_autodownload", true);

        //Setting up the android driver that our appium server is running on that URL and port with the options cabability
        driver = new AndroidDriver(serverbuild.getUrl(), options);

        // ✅ Initialize page objects here
        formPage = new FormPage(driver);
        productCatalogue = new ProductCatalogue(driver);
        cartPage = new CartPage(driver);
    }

    @AfterClass(alwaysRun = true)
    public void AppiumServerAndroidDriverStopConfig() {
        if (driver != null) driver.quit();
        if (serverbuild != null) serverbuild.stop();

    }

}
