package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class IndexPage {

    WebDriver driver;
    WebDriverWait wait;

    public IndexPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    By registerLink = By.linkText("Register");

    By firstName = By.id("customer.firstName");
    By lastName = By.id("customer.lastName");
    By address = By.id("customer.address.street");
    By city = By.id("customer.address.city");
    By state = By.id("customer.address.state");
    By zipCode = By.id("customer.address.zipCode");
    By phone = By.id("customer.phoneNumber");
    By ssn = By.id("customer.ssn");

    By username = By.id("customer.username");
    By password = By.id("customer.password");
    By confirmPassword = By.id("repeatedPassword");

    By registerButton = By.xpath("//input[@value='Register']");

    By loginUsername = By.name("username");
    By loginPassword = By.name("password");
    By loginButton = By.xpath("//input[@value='Log In']");

    By overviewLink = By.linkText("Accounts Overview");
    By findTransactionLink = By.linkText("Find Transactions");

    By accountRows = By.cssSelector("#accountTable tbody tr");
    By firstAccountLink = By.cssSelector("#accountTable tbody tr td a");

    By accountId = By.id("accountId");
    By balance = By.id("balance");

    By amountSearch = By.id("criteria.amount");
    By findButton = By.id("findByAmount");

    By errorMsg = By.cssSelector(".error");

    By transferLink = By.linkText("Transfer Funds");
    By transferAmount = By.id("amount");
    By transferButton = By.xpath("//input[@value='Transfer']");

    By billPayLink = By.linkText("Bill Pay");
    By payeeName = By.name("payee.name");
    By payeeAddress = By.name("payee.address.street");
    By payeeCity = By.name("payee.address.city");
    By payeeState = By.name("payee.address.state");
    By payeeZip = By.name("payee.address.zipCode");
    By payeePhone = By.name("payee.phoneNumber");
    By payeeAccount = By.name("payee.accountNumber");
    By verifyAccount = By.name("verifyAccount");
    By billAmount = By.name("amount");
    By sendPayment = By.xpath("//input[@value='Send Payment']");

    public void clickRegister() {
        driver.findElement(registerLink).click();
    }

    public void registerUser(String user, String pass) {

        driver.findElement(firstName).sendKeys("Test");
        driver.findElement(lastName).sendKeys("User");
        driver.findElement(address).sendKeys("Chennai");
        driver.findElement(city).sendKeys("Chennai");
        driver.findElement(state).sendKeys("TN");
        driver.findElement(zipCode).sendKeys("600001");
        driver.findElement(phone).sendKeys("9876543210");
        driver.findElement(ssn).sendKeys("12345");

        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(pass);

        driver.findElement(registerButton).click();
    }

    public void login(String user, String pass) {

        driver.findElement(loginUsername).sendKeys(user);
        driver.findElement(loginPassword).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public void openAccountsOverview() {
        driver.findElement(overviewLink).click();
    }

    public int getAccountRowsCount() {
        return driver.findElements(accountRows).size();
    }

    public void openFirstAccount() {
        driver.findElement(firstAccountLink).click();
    }

    public String getAccountNumber() {
        return driver.findElement(accountId).getText();
    }

    public String getBalance() {
        return driver.findElement(balance).getText();
    }

    public void goBack() {
        driver.navigate().back();
    }

    public boolean isOverviewDisplayed() {
        return driver.findElement(overviewLink).isDisplayed();
    }

    public void openFindTransactions() {
        driver.findElement(findTransactionLink).click();
    }

    public void searchByAmount(String amt) {
        WebElement field = driver.findElement(amountSearch);
        field.clear();
        field.sendKeys(amt);
        driver.findElement(findButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }

    public void clickTransferFunds() {
        driver.findElement(transferLink).click();
    }

    public void transferFunds(String amount) {
        driver.findElement(transferAmount).sendKeys(amount);
        driver.findElement(transferButton).click();
    }

    public String getTransferMessage() {
        return driver.getPageSource();
    }

    public void clickBillPay() {
        driver.findElement(billPayLink).click();
    }
    public void submitEmptyBillPay() {
        driver.findElement(sendPayment).click();
    }
}