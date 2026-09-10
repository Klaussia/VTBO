import INTERNET_BANK.Chrome.MobileWeb.ChromeSmoke;
import INTERNET_BANK.Chrome.MobileWeb.Chrome_FirstLogin;
import Settings.CrossPlatformClasses.TestBase;
import org.junit.jupiter.api.Test;


public class RunWebChrome extends TestBase {
    @Test
    public void start(){
        Chrome_FirstLogin firstLoginIbTest = new Chrome_FirstLogin(driver);
        firstLoginIbTest
                .fillNumber("9120845640")
                .fillSmsCode("000000")
                .fillClaudeCode("1212")
                .cancelWebAuth();
    }

    @Test
    public void runTestsWithClaudeCode(){
        ChromeSmoke chromeSmoke = new ChromeSmoke(driver);
        chromeSmoke
                .fillNumber("9180419274")
                .fillSmsCode("000000")
                .fillClaudeCode("1212")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithPassword(){
        ChromeSmoke chromeSmoke = new ChromeSmoke(driver);
        chromeSmoke
                .fillNumber("9158301711")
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
        ChromeSmoke chromeSmoke = new ChromeSmoke(driver);
        chromeSmoke
                .fillNumber("9158301711")
                .fillSmsCode("000000")
                .fillClaudeCode("111111")
                .fillClaudeCode("111111")
                .fillClaudeCode("111111")
                .fillPassword("123123Qqw!")
                .pressButtonContinue()
                .setClaudeCode("353521")
                .repeatClaudeCode("353521")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithIncorrectSmsCode(){
        ChromeSmoke chromeSmoke = new ChromeSmoke(driver);
        chromeSmoke
                .fillNumber("9180419274")
                .fillIncorrectSmsCode("111111")
                .fillIncorrectSmsCode("000000")
                .fillClaudeCode("1212")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithResendSmsCode(){
        ChromeSmoke chromeSmoke = new ChromeSmoke(driver);
        chromeSmoke
                .fillNumber("9180419274")
                .resendSmsCodeButton()
                .fillSmsCode("000000")
                .fillClaudeCode("1212")
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithPriorityPassword(){
        ChromeSmoke chromeSmoke = new ChromeSmoke(driver);
        chromeSmoke
                .fillNumber("9199992927")
                .fillSmsCode("000000")
                .fillPassword("123123Qq!")
                .pressButtonContinue()
                .setClaudeCode("353521")
                .repeatClaudeCode("353521")
                .pressOnPassButton()
                .checkCancelWebAuth()
                .checkAuthentication();
    }

    @Test
    public void runTestWithNoBio(){
        ChromeSmoke chromeSmoke = new ChromeSmoke(driver);
        chromeSmoke
                .fillNumber("9194255010")
//                .fillNumber("9153203206")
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

    @Test
    public void runTestWithNoBioPP(){
        ChromeSmoke chromeSmoke = new ChromeSmoke(driver);
        chromeSmoke
                .fillNumber("9153203206")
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
