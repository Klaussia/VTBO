package Settings.Android;

import EnumLocators.MOBILE_BANK.ENUM.LoginScreen;
import EnumLocators.MOBILE_BANK.ENUM.TestSettingsScreen;
import Settings.CrossPlatformClasses.TestBase;
import io.appium.java_client.AppiumDriver;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class Android_BaseTest extends TestBase {

    public Android_BaseTest(AppiumDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public Android_BaseTest() {
    }

    protected void setWait(By elementBy){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementBy));
    }

    protected void tapElement(By elementBy){
        setWait(elementBy);
        driver.findElement(elementBy).click();
    }

    protected void tapElement(TestSettingsScreen element) {
        setWait(element.getLocator());
        driver.findElement(element.getLocator()).click();
    }

    protected void tapElement(LoginScreen element) {
        setWait(element.getLocator());
        driver.findElement(element.getLocator()).click();
    }

    protected void fillText(By elementBy, String text){
        setWait(elementBy);
        Actions actions = new Actions(driver);
        for (char input : text.toCharArray()){
            actions.sendKeys(String.valueOf(input)).pause(120);
        }
        actions.perform();
    }

    protected void fillText(LoginScreen element, String text){
        setWait(element.getLocator());
        Actions actions = new Actions(driver);
        for (char input : text.toCharArray()){
            actions.sendKeys(String.valueOf(input)).pause(120);
        }
        actions.perform();
    }

    protected void fillText(TestSettingsScreen element, String text){
        setWait(element.getLocator());
        Actions actions = new Actions(driver);
        for (char input : text.toCharArray()){
            actions.sendKeys(String.valueOf(input)).pause(120);
        }
        actions.perform();
    }

    protected void getListOfElements(By elementBy, String text) {
        setWait(elementBy);
        List<WebElement> elements = driver.findElements(elementBy);
        System.out.println("Элементов найдено: " + elements.size());
        driver.findElement(By.xpath("//input[@name='otpInput']")).click();
        for (int i = 0; i < elements.size(); i++) {
            driver.findElement(By.xpath("//input[@name='otpInput']")).sendKeys(text);
        }
    }
    protected void getListOfClaudeCode(By elementBy, String text) {
        setWait(elementBy);
        List<WebElement> elements = driver.findElements(elementBy);
        System.out.println("Элементов найдено: " + elements.size());
        driver.findElement(By.xpath("//input[@type='password']")).click();
        for (int i = 0; i < elements.size(); i++) {
            driver.findElement(By.xpath("//input[@type='password']")).sendKeys(text);
        }
    }
    protected void clearEntryField(By elementBy){
        setWait(elementBy);
        driver.findElement(elementBy).clear();
    }
    protected boolean elementVisible(By elementBy){
        setWait(elementBy);
        driver.findElement(elementBy).isDisplayed();
        return true;
    }

    protected void scrollToElement(By elementBy){
        WebElement scroll = driver.findElement(elementBy);
        int centerX = scroll.getRect().x + (scroll.getSize().width/2);
        double startY = scroll.getRect().y + (scroll.getSize().height * 0.7);
        double endY = scroll.getRect().y + (scroll.getSize().height * -6.5);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
        Sequence swipe = new Sequence(finger, 2);
        swipe.addAction(finger.createPointerMove(Duration.ofSeconds(0),PointerInput.Origin.viewport(),centerX,(int)startY));
        swipe.addAction(finger.createPointerDown(0));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), centerX, (int)endY));
        driver.perform(Arrays.asList(swipe));
    }
    protected void elementIsDisplayed(By elementBy){
        setWait(elementBy);
        Assertions.assertTrue(driver.findElement(elementBy).isDisplayed(), "Элемент не отображается + "+ elementBy +" ");
    }

    protected void elementIsDisplayed(LoginScreen element){
        setWait(element.getLocator());
        Assertions.assertTrue(driver.findElement(element.getLocator()).isDisplayed(), "Элемент не отображается + "+ element +" ");
    }

    protected void elementIsDisplayed(TestSettingsScreen element){
        setWait(element.getLocator());
        Assertions.assertTrue(driver.findElement(element.getLocator()).isDisplayed(), "Элемент не отображается + "+ element +" ");
    }
    protected void longTouch(By elementBy) {
        WebElement element = driver.findElement(elementBy);
        int x = element.getRect().x + (element.getSize().width) / 2;
        double y = element.getRect().y + (element.getSize().height / 2);
        double end_y = element.getRect().y + (element.getSize().height / 2);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longTouch = new Sequence(finger, 1);
        longTouch.addAction(finger.createPointerMove(Duration.ofSeconds(0),PointerInput.Origin.viewport(), x,(int)y));
        longTouch.addAction(finger.createPointerDown(0));
        longTouch.addAction(finger.createPointerMove(Duration.ofMillis(300),PointerInput.Origin.viewport(), x,(int)end_y));
        driver.perform(Arrays.asList(longTouch));
    }

}
