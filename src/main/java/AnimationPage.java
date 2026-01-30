import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AnimationPage {

    private AppiumDriver driver;
    private WebDriverWait wait;

    public AnimationPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    private AppiumBy animationMenu =
            (AppiumBy) AppiumBy.accessibilityId("Animation");

    private AppiumBy defaultLayoutAnimations =
            (AppiumBy) AppiumBy.accessibilityId("Default Layout Animations");

    private AppiumBy addNewButton =
            (AppiumBy) AppiumBy.androidUIAutomator(
                    "new UiSelector().resourceId(\"io.appium.android.apis:id/addNewButton\")"
            );


    public void openAnimationMenu() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(animationMenu)
        ).click();
    }

    public void openDefaultLayoutAnimations() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(defaultLayoutAnimations)
        ).click();
    }

    public boolean isAddNewButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(addNewButton)
        ).isDisplayed();
    }
}
