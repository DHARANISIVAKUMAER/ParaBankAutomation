import Pages.IndexPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;
public class BaseTest {
    WebDriver driver;
    IndexPage index;
    String username;
    String password = "Test123";

    @BeforeMethod
    void preprocess() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        index = new IndexPage(driver);
        username = "user" + System.currentTimeMillis();
    }

    @AfterMethod
    void postprocess() {
        driver.quit();
    }
}