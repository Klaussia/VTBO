package MOBILE_BANK.HYBRID_PLUS;

import Settings.Android.Android_BaseTest;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

import static EnumLocators.MOBILE_BANK.ENUM.LoginScreen.*;
import static EnumLocators.MOBILE_BANK.ENUM.SmsScreen.*;


public class SmokeLoginTest extends Android_BaseTest {
    public SmokeLoginTest(AppiumDriver driver){
        super(driver);
    }

    public SmokeLoginTest fillNumber(String number){
        tapElement(PHONE_NUMBER_INPUT);
        fillText(PHONE_NUMBER_INPUT,number);
        return this;
    }

    public SmokeLoginTest pressContinue(){
        tapElement(BUTTON_CONTINUE);
        return this;
    }

    public SmokeLoginTest fillSmsCode(){
        fillText(By.id(String.valueOf(INPUT_SMS_FIELD.getLocator())),"000000");
        return this;
    }

    public SmokeLoginTest fillOtp(int number) {
        String otp = String.valueOf(number);
        if (!otp.matches("\\d{4,6}")) {
            throw new IllegalArgumentException("OTP должен содержать ровно 4, 5 или 6 цифр");
        }
        for (char digit : otp.toCharArray()) {
            tapElement(By.id("ru.vtb.mobilebanking.android.rc:id/button" + digit));
        }
        tapElement(By.id("android:id/button1"));
        return this;
    }

    public SmokeLoginTest changeStage(){
        tapElement(By.xpath("//android.widget.TextView[@content-desc=\"Другой способ\"]"));
        return this;
    }

    public SmokeLoginTest changeStageOnPassword(){
        tapElement(By.xpath("//android.widget.TextView[@content-desc=\"По паролю\"]"));
        return this;
    }

    public SmokeLoginTest fillPassword(String password){
        fillText(By.xpath("//ru.vtb.uikit.EditText[@content-desc=\"Пароль\"]"), password);
        tapElement(By.id("ru.vtb.mobilebanking.android.rc:id/btnContinue"));
        return this;
    }

    public SmokeLoginTest setClaudeCode(int code){
        String otp = String.valueOf(code);
        if (!otp.matches("\\d{4,6}")) {
            throw new IllegalArgumentException("OTP должен содержать ровно 4, 5 или 6 цифр");
        }
        for (char digit : otp.toCharArray()) {
            tapElement(By.id("ru.vtb.mobilebanking.android.rc:id/button" + digit));
        }
        tapElement(By.id("ru.vtb.mobilebanking.android.rc:id/btnContinue"));
        return this;
    }

    public SmokeLoginTest confirmClaudeCode(int code){
        String otp = String.valueOf(code);
        if (!otp.matches("\\d{4,6}")) {
            throw new IllegalArgumentException("OTP должен содержать ровно 4, 5 или 6 цифр");
        }
        for (char digit : otp.toCharArray()) {
            tapElement(By.id("ru.vtb.mobilebanking.android.rc:id/button" + digit));
        }
        tapElement(By.id("android:id/button1"));
        return this;
    }

    public SmokeLoginTest fillIncorrectSmsCode(){
        fillText(By.id(String.valueOf(INPUT_SMS_FIELD)),"111111");
        elementIsDisplayed(By.xpath(String.valueOf(ERROR_MESSAGE)));
        return this;
    }

    public SmokeLoginTest waitForButtonResendSms(){
        elementVisible(By.id("ru.vtb.mobilebanking.android.rc:id/btnSendRepeatedly"));
        tapElement(By.id("ru.vtb.mobilebanking.android.rc:id/btnSendRepeatedly"));
        return this;
    }

}
