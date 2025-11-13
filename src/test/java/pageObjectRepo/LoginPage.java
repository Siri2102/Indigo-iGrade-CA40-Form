package pageObjectRepo;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;

/**
 * Page Object for the Login page.
 * All element locators and action methods for login functionality.
 * XPaths are exactly as you provided.
 */
public class LoginPage {

    // ====== DRIVER SETUP ======
    private final AppiumDriver driver;

    // ====== LOCATORS ======
    @FindBy(xpath = "//XCUIElementTypeOther[@name=\"Click here to Login\"]")
    private WebElement hereToLogin;

    @FindBy(xpath = "//XCUIElementTypeTextField")
    private WebElement usernameField;

    @FindBy(xpath = "//XCUIElementTypeSecureTextField")
    private WebElement passwordField;

    @FindBy(xpath = "//XCUIElementTypeOther[@name='Sign In']")
    private WebElement loginButton;

    // ====== CONSTRUCTOR ======
    /**
     * Initializes PageFactory elements.
     * @param driver AppiumDriver instance from MobileDriverManager.
     */
    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ====== UI ACTION METHODS ======

    /** Clicks the "Click here to Login" button. */
    public void clickHereToLogin() {
        hereToLogin.click();
    }

    /** Enters the given username into the username field. */
    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    /** Enters the given password into the password field. */
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Clicks the Sign In button, waits for it to be clickable, and clicks again.
     * Handles slow UI transitions on some iOS builds.
     */
    public void clickLoginButton() {
        loginButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    /**
     * Performs full login sequence: username, password, click login.
     * @param username The username string to input
     * @param password The password string to input
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}
