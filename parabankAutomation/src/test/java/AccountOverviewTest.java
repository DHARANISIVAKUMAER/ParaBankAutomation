import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.IndexPage;
public class AccountOverviewTest extends BaseTest {

    @BeforeMethod
    public void setupUser() {

        index.clickRegister();
        index.registerUser(username, password);
        index.login(username, password);
    }

    @Test
    public void verifyAccountsOverviewPage() {

        index.openAccountsOverview();

        Assert.assertTrue(index.getAccountRowsCount() > 0);
    }

    @Test
    public void verifyAccountDetails() {

        index.openFirstAccount();

        Assert.assertFalse(index.getAccountNumber().isEmpty());
        Assert.assertFalse(index.getBalance().isEmpty());
    }

    @Test
    public void verifyBackNavigation() {

        index.openFirstAccount();
        index.goBack();

        Assert.assertTrue(index.isOverviewDisplayed());
    }
}