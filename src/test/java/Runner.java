import MOBILE_BANK.HYBRID_PLUS.SmokeLoginTest;
import MOBILE_BANK.Settings.PrepareSettings;
import Settings.CrossPlatformClasses.TestBase;
import org.junit.jupiter.api.Test;

public class Runner extends TestBase {

    //9120845640
    final static String number = "9158301711";
    final static int claudeCode = 353521;
    final static int failClaudeCode = 111111;
    final static String password = "123123Qqw!";

    @Test
    public void smokeLoginWithOtpCode(){
        SmokeLoginTest smokeMobile = new SmokeLoginTest(driver);
        PrepareSettings setUp = new PrepareSettings(driver);
        setUp.prepareSettings();

        smokeMobile
                .fillNumber(number)
                .pressContinue()
                .fillSmsCode()
                .fillOtp(claudeCode);
    }

    @Test
    public void config(){
        PrepareSettings setUp = new PrepareSettings(driver);
        setUp.prepareSettings();

        SmokeLoginTest smokeMobile = new SmokeLoginTest(driver);
        smokeMobile
                .fillNumber(number)
                .pressContinue();
    }

    @Test
    public void smokeLoginWithPassword(){

    }

    @Test
    public void smokeWithFailedOtpCode(){

    }

    @Test
    public void smokeFailedSmsCode(){

    }

    @Test
    public void smokeResendSmsCode(){

    }
}
