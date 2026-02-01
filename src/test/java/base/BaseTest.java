package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    protected WebDriver driver;
    protected Properties prop;

    public void setup() throws Exception {

        prop = new Properties();
        prop.load(new FileInputStream("src/test/resources/config.properties"));

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get(prop.getProperty("url"));
    }

    public void tearDown() {
        try {
            Thread.sleep(2000);   // wait before closing
        } catch (Exception e) {}
        driver.quit();
    }

    public WebDriver getDriver(){
        return driver;
    }



}
