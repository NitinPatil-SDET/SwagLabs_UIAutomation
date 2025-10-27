package BaseClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {

    public static WebDriver wd;

    @BeforeClass
    public void setUp() {
        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();

        // Add Chrome options (optional)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        // Launch browser
        wd = new ChromeDriver(options);
        wd.manage().window().maximize();
        wd.get("https://www.saucedemo.com/");
    }

    @AfterClass(alwaysRun = true)
    public void () {
        if (wd != null) {
            wd.quit();
        }
    }
}
