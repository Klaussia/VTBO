package EnumLocators.MOBILE_BANK.ENUM;

import EnumLocators.MOBILE_BANK.interfaces.SmsScreenInterface;

public enum SmsScreen implements SmsScreenInterface {
    INPUT_SMS_FIELD("ru.vtb.mobilebanking.android.rc:id/etCode"),
    ERROR_MESSAGE("//android.widget.TextView[@text='Неправильный код']");

    private final String locator;

    SmsScreen(String locator) {
        this.locator = locator;
    }

    @Override
    public String getLocator() {
        return locator;
    }
}
