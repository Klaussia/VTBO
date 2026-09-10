package INTERNET_BANK.Safari;

import EnumLocators.INTERNET_BANK.ENUM.LoginPage;
import Settings.iOS.BaseIOSTest;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

import static EnumLocators.INTERNET_BANK.ENUM.LoginPage.PHONE_NUMBER;

public class Safari_FirstLogin extends BaseIOSTest {

    public Safari_FirstLogin(AppiumDriver driver) {
        super(driver);
    }

    public Safari_FirstLogin prepareSetUp(){
        driver.get("https://online.if.test.vtb.ru");
        ((JavascriptExecutor)driver).executeScript("localStorage.setItem('hostCoreSettings', " +
                "'{\"vtbid_settings\":{\"is_sms_v2_enabled\":\"false\"}}')");
        return this;
    }

    public Safari_FirstLogin fillNumber(String phoneNumber){
        for (char phone : phoneNumber.toCharArray()){
            fillText(By.cssSelector(PHONE_NUMBER.getLocator()),String.valueOf(phone));
            try {
                Thread.sleep(120);
            }catch (InterruptedException e){}
        }
        return this;
    }

    public Safari_FirstLogin clickButtonNext(){
        tapElement(By.xpath("//button[@type='submit']"));
        return this;
    }

    public Safari_FirstLogin fillSmsCode(String smsCode){
        By smsInputLocator1 = By.xpath("//input[@name=\"otpInput\"]");
        tapElement(smsInputLocator1);
        List<WebElement> otpInput = driver.findElements(By.xpath("//*[@data-test-id='auth-passcode']//div/div"));
        System.out.println(otpInput.size());
        for (int i = 0; i < otpInput.size(); i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            WebElement input =  otpInput.get(i);
            input.click();
            input.sendKeys(String.valueOf(smsCode.charAt(i)));
        }
        return this;
    }

    public Safari_FirstLogin fillClaudeCode(String claudeCode){

        return this;
    }
}
