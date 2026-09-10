package MOBILE_BANK.Settings;

import Settings.Android.Android_BaseTest;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import static EnumLocators.MOBILE_BANK.ENUM.LoginScreen.PHONE_NUMBER_INPUT;
import static EnumLocators.MOBILE_BANK.ENUM.TestSettingsScreen.*;
import static EnumLocators.MOBILE_BANK.ENUM.TestSettingsScreen.BUTTON_ACCEPT_CHANGES;
import static EnumLocators.MOBILE_BANK.ENUM.TestSettingsScreen.BUTTON_SERVICE_MENU;
import static EnumLocators.MOBILE_BANK.ENUM.TestSettingsScreen.BUTTON_TEST_EXAMPLES;
import static EnumLocators.MOBILE_BANK.ENUM.TestSettingsScreen.SET_IFT_COUNTER;

public class PrepareSettings extends Android_BaseTest {
    public PrepareSettings(AppiumDriver driver){
        super(driver);
    }

    public PrepareSettings prepareSettings(){
        pressButtonNotNow();
        enablePush();
        pressMenu();
        pressGoToDebugMenu();
        fillFieldsWithHealthchecks();
        selectTestSettings();
        return this;
    }

    private PrepareSettings pressButtonNotNow(){
        tapElement(BUTTON_NOT_NOW);
        return this;
    }

    private PrepareSettings enablePush(){
        tapElement(BUTTON_ENABLE_PUSH);
        return this;
    }

    private PrepareSettings pressMenu(){
        tapElement(BUTTON_BURGER_MENU);
        return this;
    }

    private PrepareSettings pressGoToDebugMenu(){
        tapElement(BUTTON_SERVICE_MENU);
        return this;
    }

    private PrepareSettings selectTestSettings(){
        tapElement(BUTTON_TEST_EXAMPLES);
        tapElement(SET_IFT_COUNTER);
        tapElement(BUTTON_ACCEPT_CHANGES);
        elementIsDisplayed(PHONE_NUMBER_INPUT);
        return this;
    }

    private PrepareSettings fillFieldsWithHealthchecks(){
        goToCoreSettings();
        setCoreSettings();
        importCoreSettings();
        importFileWithCoreSettings();
        backToDebugSettings();
        return this;
    }

    private PrepareSettings goToCoreSettings(){
        tapElement(BUTTON_CORESETTINGS);
        return this;
    }

    private PrepareSettings setCoreSettings(){
        tapElement(BUTTON_SET_CORESETTINGS);
        return this;
    }

    private PrepareSettings importCoreSettings(){
        tapElement(BUTTON_IMPORT_CORESETTINGS);
        return this;
    }

    private PrepareSettings importFileWithCoreSettings(){
        tapElement(FILE_WITH_CORESETTINGS);
        return this;
    }

    private PrepareSettings backToDebugSettings(){
        tapElement(BUTTON_BACK_CORESETTINGS);
        return this;
    }
}
