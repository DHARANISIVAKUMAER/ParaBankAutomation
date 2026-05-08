import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
public class FormValidationTest extends BaseTest {
    @Test
    public void verifyEmptyRegistrationForm() {
        index.clickRegister();
        driver.findElement(org.openqa.selenium.By.xpath("//input[@value='Register']")).click();
        Assert.assertTrue(driver.getPageSource().contains("is required"));
    }
    @Test
    public void verifyPasswordMismatch() {
        index.clickRegister();
        driver.findElement(org.openqa.selenium.By.id("customer.firstName")).sendKeys("Dharani");
        driver.findElement(org.openqa.selenium.By.id("customer.lastName")).sendKeys("S");
        driver.findElement(org.openqa.selenium.By.id("customer.username")).sendKeys("user123");
        driver.findElement(org.openqa.selenium.By.id("customer.password")).sendKeys("Test123");
        driver.findElement(org.openqa.selenium.By.id("repeatedPassword")).sendKeys("Wrong123");
        driver.findElement(org.openqa.selenium.By.xpath("//input[@value='Register']")).click();
        Assert.assertTrue(driver.getPageSource().contains("Passwords did not match"));
    }

    @Test
    public void verifyEmptyBillPayForm() {
        index.clickRegister();
        index.registerUser(username, password);
        index.clickBillPay();
        index.submitEmptyBillPay();
        Assert.assertTrue(driver.getPageSource().contains("required"));
    }
    @AfterMethod
    void postProcess(){
        driver.quit();
    }
}