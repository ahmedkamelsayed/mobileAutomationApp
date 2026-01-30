import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class AppTest {

    AppiumDriver driver;
    AnimationPage animationPage;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        DesiredCapabilities cap = new DesiredCapabilities();
        cap.setCapability("platformName", "Android");
        cap.setCapability("appium:deviceName", "emulator-5554");
        cap.setCapability("appium:automationName", "UiAutomator2");
        cap.setCapability("appium:appPackage", "io.appium.android.apis");
        cap.setCapability("appium:appActivity", "io.appium.android.apis.ApiDemos");

        URL url = new URL("http://127.0.0.1:4723/");
        driver = new AppiumDriver(url, cap);

        animationPage = new AnimationPage(driver);
    }

    @Test
    public void verifyAddNewButtonIsDisplayed() {

        animationPage.openAnimationMenu();
        animationPage.openDefaultLayoutAnimations();

        Assert.assertTrue(
                animationPage.isAddNewButtonDisplayed(),"Add New Button is NOT displayed"
        );
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
