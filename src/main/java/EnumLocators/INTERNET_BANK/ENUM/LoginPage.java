package EnumLocators.INTERNET_BANK.ENUM;

public enum LoginPage implements EnumLocators.INTERNET_BANK.Interfaces.LoginPage {

    PHONE_NUMBER("[data-test-id=phone-number-input_input]"),
    BUTTON_CONTINUE("//button[@type='submit']");


    private final String locator;

    LoginPage(String locator) {
        this.locator = locator;
    }

    @Override
    public String getLocator(){
        return locator;
    }
}
