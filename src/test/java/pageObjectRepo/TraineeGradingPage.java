package pageObjectRepo;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

/**
 * Page Object Model for the "Trainee Grading" Page in the app. Supports iOS
 * (XCUITest/Appium).
 */
public class TraineeGradingPage {

	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public TraineeGradingPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// ========== HEADER LABELS ==========
	/** Designation label ("Designation - Captain") */
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Designation')]")
	private WebElement designationLabel;

	// ========== FORM STATIC LABELS ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Test On')]")
	private WebElement testOnLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Registration No')]")
	private WebElement registrationNoLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Scheduled Date')]")
	private WebElement scheduledDateLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Simulator Level')]")
	private WebElement simulatorLevelLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Seat Occupied')]")
	private WebElement seatOccupiedLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Type of Check')]")
	private WebElement typeOfCheckLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'On/Take off')]")
	private WebElement onTakeOffLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Off/Landing')]")
	private WebElement offLandingLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Time Duration')]")
	private WebElement timeDurationLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Aeroplane Type')]")
	private WebElement aeroplaneTypeLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Crew Status')]")
	private WebElement crewStatusLabel;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Location')]")
	private WebElement locationLabel;

	// Methods
	public Map<String, String> getAllLabelsTextAndAssertVisibility() {
		Map<String, String> labelsText = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(testOnLabel, 5), "'Test On' label is not visible");
		labelsText.put("Test On", utils.getElementText(testOnLabel));

		Assert.assertTrue(utils.isElementDisplayed(registrationNoLabel, 1), "'Registration No' label is not visible");
		labelsText.put("Registration No", utils.getElementText(registrationNoLabel));

		Assert.assertTrue(utils.isElementDisplayed(scheduledDateLabel, 1), "'Scheduled Date' label is not visible");
		labelsText.put("Scheduled Date", utils.getElementText(scheduledDateLabel));

		Assert.assertTrue(utils.isElementDisplayed(simulatorLevelLabel, 1), "'Simulator Level' label is not visible");
		labelsText.put("Simulator Level", utils.getElementText(simulatorLevelLabel));

		Assert.assertTrue(utils.isElementDisplayed(seatOccupiedLabel, 1), "'Seat Occupied' label is not visible");
		labelsText.put("Seat Occupied", utils.getElementText(seatOccupiedLabel));

		Assert.assertTrue(utils.isElementDisplayed(typeOfCheckLabel, 1), "'Type of Check' label is not visible");
		labelsText.put("Type of Check", utils.getElementText(typeOfCheckLabel));

		Assert.assertTrue(utils.isElementDisplayed(onTakeOffLabel, 1), "'On/Take off' label is not visible");
		labelsText.put("On/Take off", utils.getElementText(onTakeOffLabel));

		Assert.assertTrue(utils.isElementDisplayed(offLandingLabel, 1), "'Off/Landing' label is not visible");
		labelsText.put("Off/Landing", utils.getElementText(offLandingLabel));

		Assert.assertTrue(utils.isElementDisplayed(timeDurationLabel, 1), "'Time Duration' label is not visible");
		labelsText.put("Time Duration", utils.getElementText(timeDurationLabel));

		Assert.assertTrue(utils.isElementDisplayed(aeroplaneTypeLabel, 1), "'Aeroplane Type' label is not visible");
		labelsText.put("Aeroplane Type", utils.getElementText(aeroplaneTypeLabel));

		Assert.assertTrue(utils.isElementDisplayed(crewStatusLabel, 1), "'Crew Status' label is not visible");
		labelsText.put("Crew Status", utils.getElementText(crewStatusLabel));

		Assert.assertTrue(utils.isElementDisplayed(locationLabel, 1), "'Location' label is not visible");
		labelsText.put("Location", utils.getElementText(locationLabel));

		return labelsText;
	}

	// ========== Selecting Day symbol / Night symbol / NA Options on DAY/NIGHT
	// Field ==========
	@FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'DAY/NIGHT')]/following::XCUIElementTypeOther[1]//XCUIElementTypeOther[3])[1]")
	private WebElement NALabel;

	@FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'DAY/NIGHT')]/following::XCUIElementTypeOther[contains(@name,'N/A')]/child::XCUIElementTypeOther[2])[2]")
	private WebElement nightLabel;

	@FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'DAY/NIGHT')]/following::XCUIElementTypeOther[contains(@name,'N/A')]/child::XCUIElementTypeOther[1])[2]")
	private WebElement dayLabel;

	// Methods
	public void tapDayLabel() {
		utils.tapOnElementUsingCenterCordinate(dayLabel);
	}

	public void tapNightLabel() {
		utils.tapOnElementUsingCenterCordinate(nightLabel);
	}

	public void tapNALabel() {
		utils.tapOnElementUsingCenterCordinate(NALabel);
	}

	// ========== FORM INTERACTIVE FIELDS ==========
	@FindBy(xpath = "//XCUIElementTypeOther[@name='Simulator']")
	private WebElement testOnValueField;

	@FindBy(xpath = "//XCUIElementTypeTextField[@value='2WCA']")
	private WebElement clearValue;
	
	@FindBy(xpath = "//XCUIElementTypeOther[@name='REGISTRATION NO']")
	private WebElement registrationNoInput;
	

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Simulator Level')]//following::XCUIElementTypeOther[1]")
	private WebElement simulatorLevelDropdown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Seat Occupied')]//following::XCUIElementTypeOther[1]")
	private WebElement seatOccupiedDropdown;

	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name, 'Simulator Level')]/following-sibling::XCUIElementTypeOther[contains(@name, 'Type of Check')]")
	private WebElement typeOfCheckDropdown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Aeroplane Type')]//following::XCUIElementTypeOther[1]")
	private WebElement aeroplaneTypeDropdown;

	@FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Type of Check')]/following-sibling::XCUIElementTypeOther)[2]")
	private WebElement onTakeOffValueField;

	@FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Type of Check')]/following-sibling::XCUIElementTypeOther)[3]")
	private WebElement offLandingValueField;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'On/Take off')]//following::XCUIElementTypeOther[1]")
	private WebElement timeDurationValueField;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Crew Status')]/following-sibling::XCUIElementTypeOther[contains(@name,'Select') or contains(@name,'Trainee PIC')]")
	private WebElement crewStatusDropdown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Location')]//following::XCUIElementTypeOther[1]")
	private WebElement locationDropdown;

	// Methods
	public void enterTestOnValue(String value) {
		utils.sendKeys(testOnValueField, value);
	}

	public void enterRegistrationNo(String registrationNo) {
		clearValue.clear();
		utils.sendKeys(registrationNoInput, registrationNo);
	}

	public void tapSimulatorLevelDropdown() {
		utils.tapOnElementUsingCenterCordinate(simulatorLevelDropdown);
	}

	public void tapSeatOccupiedDropdown() {
		utils.tapOnElementUsingCenterCordinate(seatOccupiedDropdown);
	}

	public void tapTypeOfCheckDropdown() {
		utils.tapOnElementUsingCenterCordinate(typeOfCheckDropdown);
	}

	public void tapAeroplaneTypeDropdown() {
		utils.tapOnElementUsingCenterCordinate(aeroplaneTypeDropdown);
	}

	/**
	 * Method to select any crew status option from the dropdown.
	 *
	 * @param crewStatus the option to select (e.g. "Trainee PIC", "Trainee Co-Pilot")
	 */
	public void selectCrewStatus(String crewStatus) {
	    // Tap the Crew Status dropdown
	    utils.tapOnElementUsingCenterCordinate(crewStatusDropdown);

	    // Find the option dynamically using its name
	    WebElement option = driver.findElement(
	        By.xpath("//XCUIElementTypeStaticText[@name='" + crewStatus + "']")
	    );

	    // Tap the desired option
	    utils.tapOnElementUsingCenterCordinate(option);
	}

	public void tapLocationDropdown() {
		utils.tapOnElementUsingCenterCordinate(locationDropdown);
	}

	// ========== ACTION BUTTONS ==========
	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard']")
	private WebElement discardButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Next']")
	private WebElement nextButton;

	// Methods
	public void tapDiscardButton() {
		utils.tapOnElementUsingCenterCordinate(discardButton);
	}

	public void tapNextButton() {
		utils.tapOnElementUsingCenterCordinate(nextButton);
	}

	// ========== Selecting DropDowns For Seat Occupied ==========

	@FindBy(xpath = "//XCUIElementTypeOther[@name='RHS']")
	private WebElement selectRHSFromSeatOccupied;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='LHS']")
	private WebElement selectLHSFromSeatOccupied;

	// Methods
	public void tapSelectRHSFromSeatOccupied() {
		utils.tapOnElementUsingCenterCordinate(selectRHSFromSeatOccupied);
	}

	public void tapSelectLHSFromSeatOccupied() {
		utils.tapOnElementUsingCenterCordinate(selectLHSFromSeatOccupied);
	}

	// ========== Selecting DropDowns For Type Of Check ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='SKILL TEST']/preceding-sibling::XCUIElementTypeOther[1]")
	private WebElement selectLSkillTestFromTypeOfCheck;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='IR']/preceding-sibling::XCUIElementTypeOther[1]")
	private WebElement selectIRFromTypeOfCheck;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='PPC']/preceding-sibling::XCUIElementTypeOther[1]")
	private WebElement selectPPCFromTypeOfCheck;

	// Methods
	public void tapSelectLSkillTestFromTypeOfCheck() {
		utils.tapOnElementUsingCenterCordinate(selectLSkillTestFromTypeOfCheck);
	}

	public void tapSelectIRFromTypeOfCheck() {
		utils.tapOnElementUsingCenterCordinate(selectIRFromTypeOfCheck);
	}

	public void tapSelectPPCFromTypeOfCheck() {
		utils.tapOnElementUsingCenterCordinate(selectPPCFromTypeOfCheck);
	}

	// ========== Selecting DropDowns For Crew Status ==========

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Trainee PIC']")
	private WebElement selectTraineePICFromCrewStatus;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Trainee Co-Pilot']")
	private WebElement selectTraineeCoPilotFromCrewStatus;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Licensed PIC']")
	private WebElement selectLicensedPICFromCrewStatus;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Licensed Co-Pilot']/XCUIElementTypeOther")
	private WebElement selectLicensedCoPilotFromCrewStatus;

	// Methods
	public void tapSelectTraineePICFromCrewStatus() {
		utils.tapOnElementUsingCenterCordinate(selectTraineePICFromCrewStatus);
	}

	public void tapSelectTraineeCoPilotFromCrewStatus() {
		utils.tapOnElementUsingCenterCordinate(selectTraineeCoPilotFromCrewStatus);
	}

	public void tapSelectLicensedPICFromCrewStatus() {
		utils.tapOnElementUsingCenterCordinate(selectLicensedPICFromCrewStatus);
	}

	public void tapSelectLicensedCoPilotFromCrewStatus() {
		utils.tapOnElementUsingCenterCordinate(selectLicensedCoPilotFromCrewStatus);
	}

	public boolean isSelectTraineePICFromCrewStatusVisible() {
		return utils.isElementDisplayed(selectTraineePICFromCrewStatus, 1);
	}

	public boolean isSelectTraineeCoPilotFromCrewStatusVisible() {
		return utils.isElementDisplayed(selectTraineeCoPilotFromCrewStatus, 1);
	}

	public boolean isSelectLicensedPICFromCrewStatusVisible() {
		return utils.isElementDisplayed(selectLicensedPICFromCrewStatus, 1);
	}

	public boolean isSelectLicensedCoPilotFromCrewStatusVisible() {
		return utils.isElementDisplayed(selectLicensedCoPilotFromCrewStatus, 1);
	}

	// ========== CA40/41 'i' icon ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Designation')]/preceding::XCUIElementTypeOther[contains(@name,'CA40/41')]")
	private WebElement iSymbolCA40_41;

	// Methods
	public void tapISymbolCA40_41() {
		utils.tapOnElementUsingCenterCordinate(iSymbolCA40_41);
	}

	// ========== Calender METHODS ==========
	@FindBy(xpath = "//XCUIElementTypeOther[@name='DONE']")
	private WebElement doneButtonOnCalender;

	// Methods
	public void tapDoneButtonOnCalender() {
		utils.tapOnElementUsingCenterCordinate(doneButtonOnCalender);
	}

	public boolean isDoneButtonOnCalenderVisible() {
		return utils.isElementDisplayed(doneButtonOnCalender, 2);
	}

	// ========== Select Location DropDown ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='G NOIDA']")
	private WebElement selectGNoidaFromLactionDropDown;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='BLR']")
	private WebElement selectBLRFromLactionDropDown;

	public void tapSelectGNoidaFromLocationDropDown() {
		utils.tapOnElementUsingCenterCordinate(selectGNoidaFromLactionDropDown);
	}

	public void tapSelectBLRFromLocationDropDown() {
		utils.tapOnElementUsingCenterCordinate(selectBLRFromLactionDropDown);
	}

	// Popups
	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement popUpOkButton;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please enter registration no']")
	private WebElement pleaseEnterRegistraionNoPopUp;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select seat occupied']")
	private WebElement pleaseSelectSeatOccupiedPopUp;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select type Of check']")
	private WebElement pleaseSelectTypeOfCheckPopUp;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select crew status']")
	private WebElement pleaseSelectCrewStatusPopUp;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select location']")
	private WebElement pleaseSelectLocationPopUp;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select day or night']")
	private WebElement pleaseSelectDayOrNightPopUp;

	// Methods
	public void tapPopUpOkButton() {
		utils.tapOnElementUsingCenterCordinate(popUpOkButton);
	}

	public boolean isPleaseEnterRegistrationNoPopUpVisible() {
		return utils.isElementDisplayed(pleaseEnterRegistraionNoPopUp, 1);
	}

	public String getPleaseEnterRegistrationNoPopUpText() {
		return utils.getElementText(pleaseEnterRegistraionNoPopUp);
	}

	public boolean isPleaseSelectSeatOccupiedPopUpVisible() {
		return utils.isElementDisplayed(pleaseSelectSeatOccupiedPopUp, 1);
	}

	public String getPleaseSelectSeatOccupiedPopUpText() {
		return utils.getElementText(pleaseSelectSeatOccupiedPopUp);
	}

	public boolean isPleaseSelectTypeOfCheckPopUpVisible() {
		return utils.isElementDisplayed(pleaseSelectTypeOfCheckPopUp, 1);
	}

	public String getPleaseSelectTypeOfCheckPopUpText() {
		return utils.getElementText(pleaseSelectTypeOfCheckPopUp);
	}

	public boolean isPleaseSelectCrewStatusPopUpVisible() {
		return utils.isElementDisplayed(pleaseSelectCrewStatusPopUp, 1);
	}

	public String getPleaseSelectCrewStatusPopUpText() {
		return utils.getElementText(pleaseSelectCrewStatusPopUp);
	}

	public boolean isPleaseSelectLocationPopUpVisible() {
		return utils.isElementDisplayed(pleaseSelectLocationPopUp, 1);
	}

	public String getPleaseSelectLocationPopUpText() {
		return utils.getElementText(pleaseSelectLocationPopUp);
	}

	public boolean isPleaseSelectDayOrNightPopUpVisible() {
		return utils.isElementDisplayed(pleaseSelectDayOrNightPopUp, 1);
	}

	public String getPleaseSelectDayOrNightPopUpText() {
		return utils.getElementText(pleaseSelectDayOrNightPopUp);
	}
	

}