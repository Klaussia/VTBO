package Settings.CrossPlatformClasses;
import Settings.Android.ChromeSearchEngineDialog;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class TestBase extends SetPlatform {

    @BeforeEach
    public void setUp() throws Exception {
        if (isAndroid()){
            this.driver = SetPlatform.getInstance().getDriver();
        }else if (isIOS()) {
            this.driver = SetPlatform.getInstance().getDriver();
        }else if (isWebMob()){
            this.driver = SetPlatform.getInstance().getDriver();
            prepareSetUp();
        }
    }

    @AfterEach
    public void finish(){
        if(driver != null){
            driver.quit();
        }
    }

    private void prepareSetUp(){
        driver.get("https://online.if.test.vtb.ru");
//        driver.get("https://beta.rr-ibrb.test.vtb.ru/login");
//        driver.navigate().refresh();

        ChromeSearchEngineDialog.dismissIfPresent(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.urlContains("vtb.ru"));

        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript(
                "try { window.localStorage.clear(); window.sessionStorage.clear(); } catch (e) {}");
        driver.navigate().refresh();
        wait.until(ExpectedConditions.urlContains("vtb.ru"));

        wait.until(driver -> {
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript(
                        "window.localStorage.setItem('" +
                                "hostCoreSettings', JSON.stringify" +
                                "({\"vtbid_settings\":{\"is_sms_v2_enabled\":\"false\"}}));");
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    private void forceFinishApp(){

    }
}
