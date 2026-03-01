//package base;
//
//import org.openqa.selenium.MutableCapabilities;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.remote.RemoteWebDriver;
//import org.testng.annotations.*;
//
//import java.net.URL;
//import java.util.HashMap;
//import java.util.Map;
//
//public class BaseTest {
//
//    protected WebDriver driver;
//
//    // 🔁 Change this to true when you want to run on cloud
//    boolean runOnCloud = false;
//
//    @Parameters({"browser", "os", "osVersion"})
//    @BeforeMethod
//    public void setup(
//            @Optional("Chrome") String browser,
//            @Optional("Windows") String os,
//            @Optional("10") String osVersion
//    ) throws Exception {
//
//        if (!runOnCloud) {
//            // ✅ LOCAL EXECUTION (Beginner friendly)
//            driver = new ChromeDriver();
//            driver.manage().window().maximize();
//            return;
//        }
//
//        // ☁️ CLOUD EXECUTION (Use later when URL works)
//        MutableCapabilities caps = new MutableCapabilities();
//        caps.setCapability("browserName", browser);
//
//        Map<String, Object> testmuOptions = new HashMap<>();
//        testmuOptions.put("os", os);
//        testmuOptions.put("osVersion", osVersion);
//        testmuOptions.put("name", "Playground Tests");
//        testmuOptions.put("build", "Build-1");
//        testmuOptions.put("networkLogs", true);
//        testmuOptions.put("consoleLogs", true);
//        testmuOptions.put("video", true);
//        testmuOptions.put("screenshots", true);
//
//        caps.setCapability("testmu:options", testmuOptions);
//
//        String USERNAME = "YOUR_USERNAME";
//        String ACCESS_KEY = "YOUR_ACCESS_KEY";
//
//        driver = new RemoteWebDriver(
//                new URL("https://" + USERNAME + ":" + ACCESS_KEY + "@hub.testmuai.com/wd/hub"),
//                caps
//        );
//    }
//
//    @AfterMethod
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}

package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

public class BaseTest {

    protected WebDriver driver;

    @BeforeTest
    public void setup() {
        String userName = "kamnaprakash22";
        String accessKey = "LT_U0mpiEqrrMCmBJWLRtoXPMfwgbT2N6odmsmUnsti5CIA0q0";
        String gridUrl = "@hub.lambdatest.com/wd/hub";

        try {
            this.driver = new RemoteWebDriver(
                    new URL("http://" + userName + ":" + accessKey + gridUrl),
                    getChromeOptions()
            );
        } catch (MalformedURLException e) {
            System.out.println("Could not start the remote session on LambdaTest cloud grid");
        }
    }

    public ChromeOptions getChromeOptions() {
        final var browserOptions = new ChromeOptions();
        browserOptions.setPlatformName("Windows 10");
        browserOptions.setBrowserVersion("122.0");
        final HashMap<String, Object> ltOptions = new HashMap<String, Object>();
        ltOptions.put("project", "Selenium Click Demo");
        ltOptions.put("build", "Selenium Tests");
        ltOptions.put("name", "Selenium Click method tests");
        ltOptions.put("w3c", true);
        ltOptions.put("plugin", "java-testNG");

        browserOptions.setCapability("LT:Options", ltOptions);

        return browserOptions;

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();   // Close browser
        }
    }
}