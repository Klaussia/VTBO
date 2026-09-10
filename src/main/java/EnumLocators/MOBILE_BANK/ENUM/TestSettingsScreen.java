package EnumLocators.MOBILE_BANK.ENUM;

import EnumLocators.MOBILE_BANK.interfaces.TestSettingsScreenInterface;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public enum TestSettingsScreen implements TestSettingsScreenInterface {
    BUTTON_NOT_NOW(By.xpath("//android.view.View[@content-desc='Не сейчас']")),
    BUTTON_SERVICE_MENU(By.id("ru.vtb.mobilebanking.android.rc:id/textViewDebugMenu")),
    BUTTON_ENABLE_PUSH(By.id("com.android.permissioncontroller:id/permission_allow_button")),
    BUTTON_BURGER_MENU(By.xpath("//android.widget.ImageButton[@content-desc='Доступные действия']")),
    BUTTON_TEST_EXAMPLES(By.xpath("//android.widget.TextView[@content-desc='Тестовые шаблоны']")),
    SET_IFT_COUNTER(By.xpath("//android.widget.TextView[@text='Установить контур ИФТ, Включить Гибрид+']")),
    BUTTON_ACCEPT_CHANGES(By.xpath("//android.widget.Button[@resource-id='android:id/button1']")),
    BUTTON_HEALTHCHECK(By.xpath("//android.widget.TextView[@content-desc='Коресеттинги']")),
    BUTTON_ADD_HEALTHCHECK(By.xpath("//android.view.View[@content-desc='Добавить']")),
    FILE_WITH_CORESETTINGS(By.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"core-settings.txt\"]")),
    BUTTON_IMPORT_CORESETTINGS(AppiumBy.androidUIAutomator("new UiSelector().description(\"Импортировать JSON\")")),
    BUTTON_SET_CORESETTINGS(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(1)")),
    BUTTON_BACK_CORESETTINGS(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)")),
    BUTTON_CORESETTINGS(By.xpath("//android.widget.TextView[@content-desc=\"Коресеттинги\"]"));

    private final By locator;

    TestSettingsScreen(By locator) {
        this.locator = locator;
    }

    @Override
    public By getLocator() {
        return locator;
    }
}
