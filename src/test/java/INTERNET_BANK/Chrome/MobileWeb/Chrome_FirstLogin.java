package INTERNET_BANK.Chrome.MobileWeb;

import Settings.Android.Android_BaseTest;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class Chrome_FirstLogin extends Android_BaseTest {
    public Chrome_FirstLogin(AppiumDriver driver){
        super (driver);
    }

    private static String PHONENUMBER_CONTAINER = "[data-test-id=phone-number-input_input]";
    private static String SMSCODE_CONTAINER = "[data-test-id=auth-passcode]";
    private static String CLAUDCODE_CONTAINER = "[data-test-id=passcode]";
    private static String WEBAUTH_BUTTON = "[data-test-id=cancel-webauthn-button]";

    public Chrome_FirstLogin firstSetUp(){
        driver.get("https://online.if.test.vtb.ru");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "window.localStorage.setItem('" +
                        "hostCoreSettings', JSON.stringify" +
                        "({\"vtbid_settings\":{\"is_sms_v2_enabled\":\"false\"}}));");
        return this;
    }

    public Chrome_FirstLogin fillNumber(String phoneNumber){
        tapElement(By.cssSelector(PHONENUMBER_CONTAINER));
        Actions actions = new Actions(driver);
        for (char phone : phoneNumber.toCharArray()){
            actions.sendKeys(String.valueOf(phone));
            try {
                Thread.sleep(120);
            } catch (InterruptedException e) {}
        }
        actions.perform();
        tapElement(By.xpath("//button[@type='submit']"));
        return this;
    }

    public Chrome_FirstLogin fillSmsCode(String smsCode){
        tapElement(By.cssSelector(SMSCODE_CONTAINER));
        Actions actions = new Actions(driver);
        for(char c : smsCode.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        return this;
    }

    public Chrome_FirstLogin fillClaudeCode(String OTP){
            tapElement(By.cssSelector(CLAUDCODE_CONTAINER));
            Actions actions = new Actions(driver);
            for (char otp : OTP.toCharArray()){
                actions.sendKeys(String.valueOf(otp)).pause(120);
            }
            actions.perform();
        return this;
    }

    public Chrome_FirstLogin cancelWebAuth(){
        tapElement(By.cssSelector(WEBAUTH_BUTTON));
        return this;
    }
}
