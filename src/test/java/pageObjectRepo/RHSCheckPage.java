package pageObjectRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class RHSCheckPage {
	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public RHSCheckPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// Interaction Elements
	@FindBy(xpath = "//XCUIElementTypeOther[@name='RHS TRG/CHK NOT DONE']")
	private WebElement rhsTrg_ChkNotDone;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Save and Next']")
	private WebElement saveAndNext;

	// Methods
	public void tapRhsTrgChkNotDoneButton() {
		utils.tapOnElementUsingCenterCordinate(rhsTrg_ChkNotDone);
	}

	public void tapSaveAndNextButton() {
		utils.tapOnElementUsingCenterCordinate(saveAndNext);
	}

	// Reason for Delay Popup
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Reason for Delayed Grading:']")
	private WebElement headerOfDelayPopUp;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='X']")
	private WebElement xIconOfDelayPopUp;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Submit Comment Close']//XCUIElementTypeTextView")
	private WebElement addCommentForTheDelay;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Submit Comment']")
	private WebElement submitCommentForDelayPopUp;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Close']")
	private WebElement closeCommentForDelayPopUp;

	// Methods
	public boolean isHeaderOfDelayPopUpVisible() {
		return utils.isElementDisplayed(headerOfDelayPopUp, 2);
	}

	public void tapXIconOfDelayPopUp() {
		utils.tapOnElementUsingCenterCordinate(xIconOfDelayPopUp);
	}

	public void enterCommentForDelay(String comment) {
		utils.sendKeys(addCommentForTheDelay, comment);
	}

	public void tapSubmitCommentForDelayPopUp() {
		utils.tapOnElementUsingCenterCordinate(submitCommentForDelayPopUp);
	}

	public void tapCloseCommentForDelayPopUp() {
		utils.tapOnElementUsingCenterCordinate(closeCommentForDelayPopUp);
	}

	// Instructor Acknowldgement Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='INSTRUCTOR ACKNOWLEDGEMENT']")
	private WebElement instructorAcknowldgementHeader;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='X']")
	private WebElement xIconInstructorAcknowldgement;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Submit']")
	private WebElement submitInstructorAcknowldgement;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'hereby confirm that I have communicated')]")
	private WebElement instructorAcknowldgementPopUpContent;

	// Methods
	public boolean isInstructorAcknowledgementHeaderVisible() {
		return utils.isElementDisplayed(instructorAcknowldgementHeader, 2);
	}

	public void tapXIconInstructorAcknowledgement() {
		utils.tapOnElementUsingCenterCordinate(xIconInstructorAcknowldgement);
	}

	public void tapSubmitInstructorAcknowledgement() {
		utils.tapOnElementUsingCenterCordinate(submitInstructorAcknowldgement);
	}

	public String getInstructorAcknowledgementPopUpContentText() {
		return utils.getElementText(instructorAcknowldgementPopUpContent);
	}

}
