package pageObjectRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class GradingModule {

	// ========== DRIVER & UTIL ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	// ========== CONSTRUCTOR ==========
	public GradingModule(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name, 'Back')])[last()]")
	private WebElement backButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Discard']")
	private WebElement discardButton;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Next']")
	private WebElement nextButton;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,'1 FLIGHT PREPARATION')])[3]")
	private WebElement flightPreparationPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,' TAKE-OFF(s)')])[3]")
	private WebElement takeOffsPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,'FLIGHT MANOEUVRES AND PROCEDURES')])[3]")
	private WebElement flightManoeuvresPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,'Normal and abnormal operations')])[3]")
	private WebElement normalAbnormalSystemsPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,'Abnormal and emergency procedures')])[3]")
	private WebElement emergencyProceduresPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,'M IR ILS-approaches')])[3]")
	private WebElement ilsApproachPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,'MISSED APPROACH PROCEDURES')])[3]")
	private WebElement missedApproachPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,'LANDING')])[3]")
	private WebElement landingPanel;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'Back')]/following::XCUIElementTypeOther[contains(@name,'LOW VISIBILITY OPERATIONS')])[3]")
	private WebElement lowVisibilityOpsPanel;

	// Methods
	public boolean isBackButtonVisible() {
		return utils.isElementDisplayed(backButton, 2);
	}

	public void tapBackButton() {
		utils.tapOnElementUsingCenterCordinate(backButton);
	}

	public boolean isDiscardButtonVisible() {
		return utils.isElementDisplayed(discardButton, 1);
	}

	public void tapDiscardButton() {
		utils.tapOnElementUsingCenterCordinate(discardButton);
	}

	public boolean isNextButtonVisible() {
		return utils.isElementDisplayed(nextButton, 1);
	}

	public void tapNextButton() {
		utils.tapOnElementUsingCenterCordinate(nextButton);
	}

	public boolean isFlightPreparationPanelVisible() {
		return utils.isElementDisplayed(flightPreparationPanel, 1);
	}

	public void tapFlightPreparationPanel() {
		utils.tapOnElementUsingCenterCordinate(flightPreparationPanel);
	}

	public boolean isTakeOffsPanelVisible() {
		return utils.isElementDisplayed(takeOffsPanel, 1);
	}

	public void tapTakeOffsPanel() {
		utils.tapOnElementUsingCenterCordinate(takeOffsPanel);
	}

	public boolean isFlightManoeuvresPanelVisible() {
		return utils.isElementDisplayed(flightManoeuvresPanel, 1);
	}

	public void tapFlightManoeuvresPanel() {
		utils.tapOnElementUsingCenterCordinate(flightManoeuvresPanel);
	}

	public boolean isNormalAbnormalSystemsPanelVisible() {
		return utils.isElementDisplayed(normalAbnormalSystemsPanel, 1);
	}

	public void tapNormalAbnormalSystemsPanel() {
		utils.tapOnElementUsingCenterCordinate(normalAbnormalSystemsPanel);
	}

	public boolean isEmergencyProceduresPanelVisible() {
		return utils.isElementDisplayed(emergencyProceduresPanel, 1);
	}

	public void tapEmergencyProceduresPanel() {
		utils.tapOnElementUsingCenterCordinate(emergencyProceduresPanel);
	}

	public boolean isIlsApproachPanelVisible() {
		return utils.isElementDisplayed(ilsApproachPanel, 1);
	}

	public void tapIlsApproachPanel() {
		utils.tapOnElementUsingCenterCordinate(ilsApproachPanel);
	}

	public boolean isMissedApproachPanelVisible() {
		return utils.isElementDisplayed(missedApproachPanel, 1);
	}

	public void tapMissedApproachPanel() {
		utils.tapOnElementUsingCenterCordinate(missedApproachPanel);
	}

	public boolean isLandingPanelVisible() {
		return utils.isElementDisplayed(landingPanel, 1);
	}

	public void tapLandingPanel() {
		utils.tapOnElementUsingCenterCordinate(landingPanel);
	}

	public boolean isLowVisibilityOpsPanelVisible() {
		return utils.isElementDisplayed(lowVisibilityOpsPanel, 1);
	}

	public void tapLowVisibilityOpsPanel() {
		utils.tapOnElementUsingCenterCordinate(lowVisibilityOpsPanel);
	}

	// === Section: Flight Preparation ===

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Performance calculation')]")
	private WebElement task_1_1_PerformanceCalc;

	@FindBy(xpath = "(//XCUIElementTypeOther[@name='YES'])[1]")
	private WebElement task_1_1_Yes;

	@FindBy(xpath = "(//XCUIElementTypeOther[@name='NO'])[1]")
	private WebElement task_1_1_No;

	// Methods
	public boolean isTask_1_1_PerformanceCalcVisible() {
		return utils.isElementDisplayed(task_1_1_PerformanceCalc, 1);
	}

	public String getTask_1_1_PerformanceCalcText() {
		return utils.getElementText(task_1_1_PerformanceCalc);
	}

	public void tapTask_1_1_Yes() {
		utils.tapOnElementUsingCenterCordinate(task_1_1_Yes);
	}

	public boolean isTask_1_1_YesVisible() {
		return utils.isElementDisplayed(task_1_1_Yes, 1);
	}

	public void tapTask_1_1_No() {
		utils.tapOnElementUsingCenterCordinate(task_1_1_No);
	}

	public boolean isTask_1_1_NoVisible() {
		return utils.isElementDisplayed(task_1_1_No, 1);
	}

	// === For Grade (PRO/KNO) ===

	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'PRO')]/following::XCUIElementTypeButton[contains(@name,'3')][1]")
	private WebElement proGrade3;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='KNO']/following::XCUIElementTypeButton[@name='3'][1]")
	private WebElement knoGrade3;

	// Methods
	public boolean isProGrade3Visible() {
		return utils.isElementDisplayed(proGrade3, 2);
	}

	public void tapProGrade3() {
		utils.tapOnElementUsingCenterCordinate(proGrade3);
	}

	public boolean isKnoGrade3Visible() {
		return utils.isElementDisplayed(knoGrade3, 2);
	}

	public void tapKnoGrade3() {
		utils.tapOnElementUsingCenterCordinate(knoGrade3);
	}

}
