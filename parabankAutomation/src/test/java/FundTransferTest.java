import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FundTransferTest extends BaseTest {

    @BeforeMethod
    public void setupUser() {
        index.clickRegister();
        index.registerUser(username, password);
        index.login(username, password);
    }

    @Test
    public void verifyTransferFunds() {

        index.clickTransferFunds();
        index.transferFunds("100");

        Assert.assertTrue(index.getTransferMessage().contains("Transfer"));
    }

    @Test
    public void verifyInvalidTransfer() {

        index.clickTransferFunds();
        index.transferFunds("abc");

        Assert.assertTrue(driver.getPageSource().contains("error"));
    }
}