package pageObjectRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class RHSPage {
	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public RHSPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// Static Texts
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Form CA40/41 has been submitted. Please proceed with completing the RHS form']")
	private WebElement staticTextRHSHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Training Device')]")
	private WebElement staticTextRHSTrainingDevice;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Registration No')]")
	private WebElement staticTextRHSRegistrationNo;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Scheduled Date')]")
	private WebElement staticTextRHSScheduledDate;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Duration')]")
	private WebElement staticTextRHSDuration;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Simulator Level')]")
	private WebElement staticTextRHSSimulatorLevel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Location')]")
	private WebElement staticTextRHSLocation;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'RHS Training')]")
	private WebElement staticTextRHSTraining;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'RHS Check')]")
	private WebElement staticTextRHSCheck;

	// Methods
	public void assertAllRhsTableStaticTextsVisible() {
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSHeader, 10), "RHS Header not visible");
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSTrainingDevice, 1), "Training Device not visible");
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSRegistrationNo, 1), "Registration No not visible");
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSScheduledDate, 1), "Scheduled Date not visible");
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSDuration, 1), "Duration not visible");
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSSimulatorLevel, 1), "Simulator Level not visible");
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSLocation, 1), "Location not visible");
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSTraining, 1), "Training not visible");
		Assert.assertTrue(utils.isElementDisplayed(staticTextRHSCheck, 1), "Check not visible");
	}

	// Interaction Elements
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'REGISTRATION NO')]/child::XCUIElementTypeTextField")
	private WebElement registrationNoField;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'RHS Training')]/following-sibling::XCUIElementTypeOther")
	private WebElement checkBoxRHSTraining;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'RHS Check')]/following-sibling::XCUIElementTypeOther")
	private WebElement checkBoxRHSCheck;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='RHS TRG/CHK NOT DONE']")
	private WebElement rhsTrg_ChkNotDone;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Save and Next']")
	private WebElement saveAndNext;

	// Interaction Methods
	public void enterRegistrationNo(String regNumber) {
		utils.sendKeys(registrationNoField,regNumber);
	}

	public void tapCheckBoxRHSTraining() {
		utils.tapOnElementUsingCenterCordinate(checkBoxRHSTraining);
	}

	public void tapCheckBoxRHSCheck() {
		utils.tapOnElementUsingCenterCordinate(checkBoxRHSCheck);
	}

	public void tapRhsTrgChkNotDoneButton() {
		utils.tapOnElementUsingCenterCordinate(rhsTrg_ChkNotDone);
	}

	public void tapSaveAndNextButton() {
		utils.tapOnElementUsingCenterCordinate(saveAndNext);
	}

	// Pop Ups
	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement popUpRHSOkButton;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Confirm RHS Training for')]")
	private WebElement popUpRHSTrainingHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Confirm Both RHS Check and Training for')]")
	private WebElement popUpRHSCheckHeader;

	// Methods
	public void clickPopUpRHSOkButton() {
		utils.tapOnElementUsingCenterCordinate(popUpRHSOkButton);
	}

	public boolean isPopUpRHSTrainingHeaderVisible() {
		return utils.isElementDisplayed(popUpRHSTrainingHeader, 2);
	}

	public String getPopUpRHSTrainingHeaderText() {
		return utils.getElementText(popUpRHSTrainingHeader);
	}

	public boolean isPopUpRHSCheckHeaderVisible() {
		return utils.isElementDisplayed(popUpRHSCheckHeader, 1);
	}

	public String getPopUpRHSCheckHeaderText() {
		return utils.getElementText(popUpRHSCheckHeader);
	}

	// If registartion number is not added
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please enter registration number')]")
	private WebElement pleseEnterRegistrationNumberPopup;

	// Methods
	public boolean isPleaseEnterRegistrationNumberPopupVisible() {
		return utils.isElementDisplayed(pleseEnterRegistrationNumberPopup, 2);
	}

	public String getPleaseEnterRegistrationNumberPopupText() {
		return utils.getElementText(pleseEnterRegistrationNumberPopup);
	}

	// After clicking on 'Save and Next Button'
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'You have selected RHS Training and RHS Check for')]")
	private WebElement popuUpAfterClickingNextHeader;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='Yes']")
	private WebElement selectYesFromPopuUpAfterClickingNext;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='No']")
	private WebElement selectNoFromPopuUpAfterClickingNext;

	// Methods
	public boolean isPopuUpAfterClickingNextHeaderVisible() {
		return utils.isElementDisplayed(popuUpAfterClickingNextHeader, 2);
	}

	public String getPopuUpAfterClickingNextHeaderText() {
		return utils.getElementText(popuUpAfterClickingNextHeader);
	}

	public void clickSelectYesFromPopuUpAfterClickingNext() {
		utils.tapOnElementUsingCenterCordinate(selectYesFromPopuUpAfterClickingNext);
	}

	public void clickSelectNoFromPopuUpAfterClickingNext() {
		utils.tapOnElementUsingCenterCordinate(selectNoFromPopuUpAfterClickingNext);
	}

	// If no Check Box selected
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please select any checkbox')]")
	private WebElement noCheckBoxSelectedPopUp;

	// Methods
	public boolean isNoCheckBoxSelectedPopUpVisible() {
		return utils.isElementDisplayed(noCheckBoxSelectedPopUp, 2);
	}

	public String getNoCheckBoxSelectedPopUpText() {
		return utils.getElementText(noCheckBoxSelectedPopUp);
	}

	// If selected RHS Training Check Box
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'You have selected RHS Training for')]")
	private WebElement rhsTrainingCheckBoxSelectedAndClickedOnNext;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'You have selected RHS Training and RHS Check for')]")
	private WebElement bothCheckBoxSelectedAndClickedOnNext;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'You have selected RHS Check for')]")
	private WebElement rhsCheckCheckBoxSelectedAndClickedOnNext;

	// Methods
	public boolean isRhsTrainingCheckBoxSelectedAndClickedOnNextVisible() {
		return utils.isElementDisplayed(rhsTrainingCheckBoxSelectedAndClickedOnNext, 2);
	}

	public String getRhsTrainingCheckBoxSelectedAndClickedOnNextText() {
		return utils.getElementText(rhsTrainingCheckBoxSelectedAndClickedOnNext);
	}

	public boolean isBothCheckBoxSelectedAndClickedOnNextVisible() {
		return utils.isElementDisplayed(bothCheckBoxSelectedAndClickedOnNext, 2);
	}

	public String getBothCheckBoxSelectedAndClickedOnNextText() {
		return utils.getElementText(bothCheckBoxSelectedAndClickedOnNext);
	}

	public boolean isRhsCheckCheckBoxSelectedAndClickedOnNextVisible() {
		return utils.isElementDisplayed(rhsCheckCheckBoxSelectedAndClickedOnNext, 2);
	}

	public String getRhsCheckCheckBoxSelectedAndClickedOnNextText() {
		return utils.getElementText(rhsCheckCheckBoxSelectedAndClickedOnNext);
	}

	// Locating the Tabs

	@FindBy(xpath = "(//XCUIElementTypeButton[contains(@name,'Grading ')])[1]")
	private WebElement gradingTab;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Training')]")
	private WebElement trainingTab;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Check')]")
	private WebElement checkTab;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Grading Complete')]")
	private WebElement gradingCompleteTab;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name,'History')]")
	private WebElement historyTab;

	// Methods
	public void tapGradingTab() {
		utils.tapOnElementUsingCenterCordinate(gradingTab);
	}

	public void tapTrainingTab() {
		utils.tapOnElementUsingCenterCordinate(trainingTab);
	}

	public void tapCheckTab() {
		utils.tapOnElementUsingCenterCordinate(checkTab);
	}

	public void tapGradingCompleteTab() {
		utils.tapOnElementUsingCenterCordinate(gradingCompleteTab);
	}

	public void tapHistoryTab() {
		utils.tapOnElementUsingCenterCordinate(historyTab);
	}

	// locating i symob RHS Component_(RHS)
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Designation')]/following-sibling::XCUIElementTypeOther//XCUIElementTypeOther[contains(@name,'RHS Component_(RHS)')]")
	private WebElement iSymbolRHSComponent;

	// Methods
	public boolean isISymbolRHSComponentVisible() {
		return utils.isElementDisplayed(iSymbolRHSComponent, 2);
	}

	public void tapISymbolRHSComponent() {
		utils.tapOnElementUsingCenterCordinate(iSymbolRHSComponent);
	}

}
