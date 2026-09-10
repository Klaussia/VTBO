package INTERNET_BANK.Chrome.Web;

import Settings.SeleniumFramework.BaseTestSelenium;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginWithPassword extends BaseTestSelenium {
    public LoginWithPassword(WebDriver driver) {
        super(driver);
    }


    public LoginWithPassword fillNumber(String number){
        for (char c : number.toCharArray()){
            fillText(By.cssSelector("[data-test-id=phone-number-input_input]"), String.valueOf(c));
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        tapElement(By.xpath("//button[@type='submit']"));
        return this;
    }

    public LoginWithPassword fillSmsCode(String smsCode){
        tapElement(By.cssSelector("[data-test-id=auth-passcode]"));
        Actions actions = new Actions(driver);
        for(char c : smsCode.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        return this;
    }

    public LoginWithPassword changeStagePassword(){
        tapElement(By.xpath("//button[@type='button']//*[contains(., 'Другой ')]"));
        tapElement(By.xpath("//*[text()='Пароль']"));
        return this;
    }

    public LoginWithPassword fillPassword(String password){
        tapElement(By.xpath("//input[@type='password']"));
        Actions actions = new Actions(driver);
        for(char c : password.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        return this;
    }

    public LoginWithPassword pressButtonContinue(){
        tapElement(By.cssSelector("[data-test-id=submit-cloud-password-button]"));
        return this;
    }

    public LoginWithPassword setClaudeCode(String claudeCode){
        tapElement(By.cssSelector("[data-test-id=set-cloud-code-input]"));
        Actions actions = new Actions(driver);
        for(char c : claudeCode.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        tapElement(By.cssSelector("[data-test-id=set-cloud-code-button]"));
        return this;
    }

    public LoginWithPassword repeatClaudeCode(String claudeCode){
        tapElement(By.cssSelector("[data-test-id=set-cloud-code-input]"));
        Actions actions = new Actions(driver);
        for(char c : claudeCode.toCharArray()){
            actions.sendKeys(String.valueOf(c)).pause(120);
        }
        actions.perform();
        return this;
    }

    public LoginWithPassword checkCancelWebAuth(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(13));
        try {
            WebElement allowButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Да, это я']"))
            );
            allowButton.click();
            Thread.sleep(500);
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

    public LoginWithPassword checkAuthentication(){
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Assertions.assertTrue(elementVisible(By.cssSelector("[data-test-id=profile_mf]")), "Элемент не найден");
        return this;
    }

    public LoginWithPassword pressOnPassButton(){
        tapElement(By.cssSelector("[data-test-id=password-priority-entry-button]"));
        return this;
    }
}
