import INTERNET_BANK.Safari.Safari_FirstLogin;
import Settings.CrossPlatformClasses.TestBase;
import org.junit.jupiter.api.Test;

public class RunSafariTests extends TestBase {


    @Test
    public void RunSafariTest(){
        Safari_FirstLogin firstLoginSafari = new Safari_FirstLogin(driver);
        firstLoginSafari.prepareSetUp();

        firstLoginSafari.fillNumber("9154984114")
                .clickButtonNext()
                .fillSmsCode("000000")
                .fillClaudeCode("1212");
    }
}
