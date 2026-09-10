import INTERNET_BANK.Chrome.Web.FirstLoginChromeSmoke;
import INTERNET_BANK.Chrome.Web.LoginWithPassword;
import Settings.SeleniumFramework.TestBaseSelenium;
import org.junit.jupiter.api.Test;

public class RunWeb extends TestBaseSelenium {

    @Test
    public void runTestsWithClaudeCode(){
        FirstLoginChromeSmoke firstLoginChromeSmoke = new FirstLoginChromeSmoke(driver);
        firstLoginChromeSmoke.fillNumber("9180419274")
                .fillSmsCode("000000")
                .fillClaudeCode("1212")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithPassword(){
        LoginWithPassword loginWithPassword = new LoginWithPassword(driver);
        loginWithPassword.fillNumber("9158301711")
                .fillSmsCode("000000")
                .changeStagePassword()
                .fillPassword("123123Qqw!")
                .pressButtonContinue()
                .setClaudeCode("353521")
                .repeatClaudeCode("353521")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithIncorrectClaudeCode(){
        FirstLoginChromeSmoke firstLoginChromeSmoke = new FirstLoginChromeSmoke(driver);
        LoginWithPassword loginWithPassword = new LoginWithPassword(driver);
        firstLoginChromeSmoke.fillNumber("9158301711")
                .fillSmsCode("000000")
                .fillClaudeCode("111111")
                .fillClaudeCode("111111")
                .fillClaudeCode("111111")
                .fillClaudeCode("111111");
        loginWithPassword.fillPassword("123123Qqw!")
                .pressButtonContinue()
                .setClaudeCode("353521")
                .repeatClaudeCode("353521")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithIncorrectSmsCode(){
        FirstLoginChromeSmoke firstLoginChromeSmoke = new FirstLoginChromeSmoke(driver);
        firstLoginChromeSmoke.fillNumber("9180419274")
                .fillIncorrectSmsCode("111111")
                .fillIncorrectSmsCode("000000")
                .fillClaudeCode("1212")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithResendSmsCode(){
        FirstLoginChromeSmoke firstLoginChromeSmoke = new FirstLoginChromeSmoke(driver);
        firstLoginChromeSmoke.fillNumber("9180419274")
                .resendSmsCodeButton()
                .fillSmsCode("000000")
                .fillClaudeCode("1212")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithPriorityPassword(){
        FirstLoginChromeSmoke firstLoginChromeSmoke = new FirstLoginChromeSmoke(driver);
        LoginWithPassword loginWithPassword = new LoginWithPassword(driver);
        firstLoginChromeSmoke.fillNumber("9199992927")
                .fillSmsCode("000000");
        loginWithPassword.fillPassword("123123Qq!")
                .pressButtonContinue()
                .setClaudeCode("353521")
                .repeatClaudeCode("353521")
                .pressOnPassButton();
        firstLoginChromeSmoke
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithNoBio(){
        FirstLoginChromeSmoke firstLoginChromeSmoke = new FirstLoginChromeSmoke(driver);
        firstLoginChromeSmoke.fillNumber("9194255010")
                .fillSmsCode("000000")
                .pressButtonBio()
                .pressButtonAnotherWay()
                .pressButtonPassword()
                .fillPassword("123123Qq!")
                .pressButtonContinue()
                .setClaudeCode("353521")
                .repeatClaudeCode("353521")
                .checkCancelWebAuth()
                .checkAuthentication();
    }


}
