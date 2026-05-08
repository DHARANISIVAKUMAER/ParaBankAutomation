import org.openqa.selenium.By;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class UserAuthenticationTest extends BaseTest {

    @Test
    public void verifyRegistration() {
        index.clickRegister();
        index.registerUser(username, password);
        Assert.assertTrue(driver.getPageSource().contains("Your account was created successfully"));
    }

    @Test
    public void verifyLogoutPage() {
        index.clickRegister();
        index.registerUser(username, password);
        driver.get("https://parabank.parasoft.com/parabank/logout.htm");
        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed());
    }
    @AfterMethod
    void postProcess(){
        driver.quit();
    }
}