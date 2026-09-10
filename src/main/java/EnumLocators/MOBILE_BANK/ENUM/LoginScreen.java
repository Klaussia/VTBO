package EnumLocators.MOBILE_BANK.ENUM;

import EnumLocators.MOBILE_BANK.interfaces.LoginScreenInterface;
import org.openqa.selenium.By;

public enum LoginScreen implements LoginScreenInterface {
    PHONE_NUMBER_INPUT(By.id("ru.vtb.mobilebanking.android.rc:id/etPhone")),
    BUTTON_CONTINUE(By.id("ru.vtb.mobilebanking.android.rc:id/btnContinue"));


    private final By locator;

    LoginScreen(By locator) {
        this.locator = locator;
    }

    @Override
    public By getLocator(){
        return locator;
    }
}
