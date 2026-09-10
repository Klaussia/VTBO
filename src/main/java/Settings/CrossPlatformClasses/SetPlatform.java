package Settings.CrossPlatformClasses;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class SetPlatform {
    /** Данные AppiumServer */
    private final static String AppiumServer = "127.0.0.1";
    private final static String AppiumPort = "4723";

    private static final String PLATFORM_WEB = "Web";
    private static final String PLATFORM_WEB_MOB = "Web_Mob";

    /** Данные для Android */
    private static final String PLATFORM_ANDROID = "Android";
    private final static String deviceNameAndroid = "emulator-5554";
    private final static String platformVersionAndroid = "15";

    private final String realDevice = "192.168.31.25:39647";
    private final String realDeviceVersion = "14";


    /** Данные для iOS */
    private static final String PLATFORM_IOS = "iOS";
    private final static String deviceNameIOS = "iPhone 16";
    private final static String platformVersionIOS = "26.0";


    private static SetPlatform instance;
    public SetPlatform (){}
    public static SetPlatform getInstance(){
        if (instance==null){
            instance = new SetPlatform();
        }
        return instance;
    }

    protected AppiumDriver driver;

    public AppiumDriver getDriver() throws Exception{
        if (this.isAndroid()){
          return initializeAndroidDriver();
        }else if (this.isIOS()){
            return initializeIOSDriver();
        }else if(this.isWebMob()){
            return initializeAndroidChromeDriver();
        }
        else {
            throw new Exception("Error, your platform is: " + this.getSystemVar());
        }
    }

    URL appiumURL = null;
    public AppiumDriver initializeAndroidDriver(){
        try {
            appiumURL = new URL("http://" + AppiumServer + ":" + AppiumPort);
            this.driver = new AndroidDriver(appiumURL,getAndroidCap());
        }catch (Exception e){
            e.printStackTrace();
        }
        return driver;
    }

    public AppiumDriver initializeIOSDriver(){
        try {
            appiumURL = new URL("http://" + AppiumServer + ":" + AppiumPort);
            this.driver = new IOSDriver(appiumURL,getIOSCap());
        }catch (Exception e){
            e.printStackTrace();
        }
        return driver;
    }

    public AppiumDriver initializeAndroidChromeDriver(){
        try {
            appiumURL = new URL("http://" + AppiumServer + ":" + AppiumPort);
            this.driver = new AndroidDriver(appiumURL, getAndroidChromeOptions());
        }catch (Exception e){
            e.printStackTrace();
        }
        return driver;
    }

    public boolean isAndroid(){
        return isPlatform(PLATFORM_ANDROID);
    }
    public boolean isWebMob(){return isPlatform(PLATFORM_WEB_MOB);}
    public boolean isWeb(){return isPlatform(PLATFORM_WEB);}
    public boolean isIOS(){return isPlatform(PLATFORM_IOS);}


    private DesiredCapabilities getAndroidCap(){
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("deviceName", deviceNameAndroid);
        capabilities.setCapability("platformName", PLATFORM_ANDROID);
        capabilities.setCapability("platformVersion", platformVersionAndroid);
        capabilities.setCapability("automationName", "UiAutomator2");
        capabilities.setCapability("appPackage","ru.vtb.mobilebanking.android.rc");
        capabilities.setCapability("noReset", false);
        File file = new File("src/test/resources/Android/", "Release_Candidate-20_17_0-27.apk");
        capabilities.setCapability("app", file.getAbsolutePath());
        return capabilities;
    }

    private UiAutomator2Options getAndroidChromeOptions(){
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(PLATFORM_ANDROID);
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(deviceNameAndroid);
        options.setPlatformVersion(platformVersionAndroid);
        options.setCapability("chromedriverExecutable","/Volumes/SSD Orico/idea/VTB_LOGIN/VTB_LOGIN/src/test/resources/chromedriver/chromedriver");
        options.withBrowserName("chrome");
        options.setNoReset(true);
        options.setCapability("acceptInsecureCerts", true);

        Map<String, Object> chromeOptions = new HashMap<>();
        chromeOptions.put("androidKeepAppDataDir", true);
        chromeOptions.put("args", List.of(
                "--ignore-certificate-errors",
                "--disable-search-engine-choice-screen",
                "--disable-fre",
                "--no-default-browser-check",
                "--no-first-run"
        ));
        options.setCapability("goog:chromeOptions", chromeOptions);
        return options;
    }

    private DesiredCapabilities getIOSCap(){
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", PLATFORM_IOS);
        capabilities.setCapability("platformVersion", platformVersionIOS);
        capabilities.setCapability("deviceName", deviceNameIOS);
        capabilities.setCapability("browserName", "Safari");
        capabilities.setCapability("automationName", "XCUITest");

        capabilities.setCapability("safari:useSimulator", true);
        capabilities.setCapability("safari:allowPopups", true);
        capabilities.setCapability("safari:ignoreFraudWarning", true);
        capabilities.setCapability("acceptInsecureCerts", true);
        capabilities.setCapability("appium:useNewWDA",false);
        capabilities.setCapability("newCommandTimeout", 1000);
        return capabilities;
    }

    private XCUITestOptions getIOSOptions(){
        XCUITestOptions options = new XCUITestOptions();
        options.setDeviceName(deviceNameIOS);
        options.setPlatformVersion(platformVersionIOS);
        options.setAutomationName("XCUITest");
        File file = new File("src/test/resources", "Wikipedia.app");
        options.setApp(file.getAbsolutePath());
        options.setWdaConnectionTimeout(Duration.ofSeconds(30));
        options.setWdaConnectionTimeout(Duration.ofSeconds(30));
        return options;
    }

    private boolean isPlatform(String my_Platform){
        String platform = this.getSystemVar();
        return my_Platform.equals(platform);
    }

    private void createAllureProperty(){
        String path = System.getProperty("allure-results.directory");
        try {
            Properties properties = new Properties();
            FileOutputStream fs = new FileOutputStream(path+"/environment.propierties");
            properties.setProperty("Environment", SetPlatform.getInstance().getSystemVar());
            properties.store(fs,"");
            fs.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    private String getSystemVar(){
        return System.getenv("PLATFORM");
    }
}
