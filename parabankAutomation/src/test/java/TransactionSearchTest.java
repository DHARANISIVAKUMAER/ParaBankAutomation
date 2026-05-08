import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class TransactionSearchTest extends BaseTest {

    @BeforeMethod
    public void setupUser() {

        index.clickRegister();
        index.registerUser(username, password);
        index.login(username, password);
    }

    @Test
    public void verifySearchByAmount() {

        index.openFindTransactions();

        index.searchByAmount("100");

        Assert.assertTrue(driver.getPageSource().contains("Find Transactions"));
    }
}