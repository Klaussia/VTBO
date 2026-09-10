package INTERNET_BANK.Chrome.MobileWeb;

import INTERNET_BANK.Chrome.Web.LoginWithPassword;
import Settings.Android.Android_BaseTest;
import Settings.Android.ChromeSearchEngineDialog;
import Settings.SeleniumFramework.BaseTestSelenium;
import io.appium.java_client.AppiumDriver;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ChromeSmoke extends Android_BaseTest {
    public ChromeSmoke(AppiumDriver driver){
        super (driver);
    }

    public ChromeSmoke fillNumber(String number){
        ChromeSearchEngineDialog.dismissIfPresent(driver);
        Assertions.assertTrue(elementVisible(By.cssSelector("[data-test-id=phone-number-input_input]")),
                "Поле ввода номера телефона не отображается");

        for (char c : number.toCharArray()){
            fillText(By.cssSelector("[data-test-id=phone-number-input_input]"), String.valueOf(c));
            try {
                Thread.sleep(120);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        tapElement(By.xpath("//button[@type='submit']"));
        return this;
    }

    public ChromeSmoke resendSmsCodeButton(){
        Assertions.assertTrue(elementVisible(By.cssSelector("[data-test-id=request-otp-button]")),
                "Кнопка не появилась");
        tapElement(By.cssSelector("[data-test-id=request-otp-button]"));
        return this;
    }

    public ChromeSmoke fillSmsCode(String smsCode){
        Assertions.assertTrue(elementVisible(By.xpath("//*[text()='Введите СМС-код']")),
                "Экран ввода смс-кода не открылся");
        tapElement(By.cssSelector("[data-test-id=auth-passcode]"));
        Actions actions = new Actions(driver);
        for(char c : smsCode.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        return this;
    }

    public ChromeSmoke fillIncorrectSmsCode(String smsCode){
        tapElement(By.cssSelector("[data-test-id=auth-passcode]"));
        Actions actions = new Actions(driver);
        for(char c : smsCode.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
            tapElement(By.cssSelector("[data-test-id=auth-passcode]"));
        }
        actions.perform();
        return this;
    }

    public ChromeSmoke fillClaudeCode(String OTP){
        Assertions.assertTrue(elementVisible(By.xpath("//*[text()='Введите код доступа']")),
                "Экран ввода кода доступа не открылся");
//        tapElement(By.cssSelector("[data-test-id=passcode]"));
        Actions actions = new Actions(driver);
        for (char otp : OTP.toCharArray()){
            tapElement(By.cssSelector("[data-test-id=passcode]"));
            actions.sendKeys(String.valueOf(otp)).pause(120);
        }
        actions.perform();
        return this;
    }

    public ChromeSmoke fillPassword(String password){
        tapElement(By.xpath("//input[@type='password']"));
        Actions actions = new Actions(driver);
        for(char c : password.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        return this;
    }

    public ChromeSmoke repeatClaudeCode(String claudeCode){
        tapElement(By.cssSelector("[data-test-id=set-cloud-code-input]"));
        Actions actions = new Actions(driver);
        for(char c : claudeCode.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        return this;
    }


    public ChromeSmoke setClaudeCode(String claudeCode){
        tapElement(By.cssSelector("[data-test-id=set-cloud-code-input]"));
        Actions actions = new Actions(driver);
        for(char c : claudeCode.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        tapElement(By.cssSelector("[data-test-id=set-cloud-code-button]"));
        return this;
    }



    public ChromeSmoke checkCancelWebAuth(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(13));
        try {
            WebElement allowButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Да, это я']"))
            );
            allowButton.click();
            Thread.sleep(200);
        }catch (TimeoutException e){
            System.out.println("Элемент не отобразился, переходим к следующему");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        try {
            WebElement cancelButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test-id=cancel-webauthn-button]"))
            );
            cancelButton.click();
        }catch (TimeoutException e){
            System.out.println("Нет элемента");
        }
        return this;
    }

    public ChromeSmoke checkAuthentication(){
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Assertions.assertTrue(elementVisible(By.cssSelector("[data-test-id=profile_mf]")), "Элемент не найден");
        return this;
    }

    public ChromeSmoke pressButtonBio(){
        tapElement(By.xpath("//*[text()='Вход по биометрии']"));
        return this;
    }

    public ChromeSmoke pressButtonAnotherWay(){
        tapElement(By.cssSelector("[data-test-id=enter-other-way-button-without-bio]"));
        return this;
    }

    public ChromeSmoke pressButtonPassword(){
        tapElement(By.xpath("//*[text()='Пароль']"));
        return this;
    }

    public ChromeSmoke pressButtonContinue(){
        tapElement(By.cssSelector("[data-test-id=submit-cloud-password-button]"));
        return this;
    }


    public ChromeSmoke changeStagePassword(){
        tapElement(By.xpath("//button[@type='button']//*[contains(., 'Другой ')]"));
        tapElement(By.xpath("//*[text()='Пароль']"));
        return this;
    }

    public ChromeSmoke pressOnPassButton(){
        tapElement(By.cssSelector("[data-test-id=password-priority-entry-button]"));
        return this;
    }
}
