package pageObjectRepo;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;
import utilities.TestDataClass;

/**
 * Page Object Model (POM) for the Grading page. Encapsulates tabs, headers,
 * table blocks, buttons, and actions.
 */
public class GradingPage {

	// ========== DRIVER & UTIL ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	// ========== CONSTRUCTOR ==========
	public GradingPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// ========== TAB ELEMENTS ==========
	@FindBy(xpath = "//XCUIElementTypeButton[@name='Grading']")
	private WebElement gradingTab;

	@FindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'Pending Grading')]")
	private WebElement pendingGradingTab;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='Grading History']")
	private WebElement gradingHistoryTab;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='SLF HISTORY']")
	private WebElement slfHistoryTab;

	// Methods
	public Map<String, String> getTabTextsAfterAssertingVisibility() {
		Map<String, String> tabTexts = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(gradingTab, 20), "'Grading' tab is not visible");
		tabTexts.put("GradingTab", utils.getElementText(gradingTab));

		Assert.assertTrue(utils.isElementDisplayed(pendingGradingTab, 1), "'Pending Grading' tab is not visible");
		tabTexts.put("PendingGradingTab", utils.getElementText(pendingGradingTab));

		Assert.assertTrue(utils.isElementDisplayed(gradingHistoryTab, 1), "'Grading History' tab is not visible");
		tabTexts.put("GradingHistoryTab", utils.getElementText(gradingHistoryTab));

		Assert.assertTrue(utils.isElementDisplayed(slfHistoryTab, 1), "'SLF HISTORY' tab is not visible");
		tabTexts.put("SlfHistoryTab", utils.getElementText(slfHistoryTab));

		return tabTexts;
	}

	// ========== TAB ACTIONS ==========
	public void clickGradingTab() {
		utils.tapOnElementUsingCenterCordinate(gradingTab);
	}

	public void clickPendingGradingTab() {
		utils.tapOnElementUsingCenterCordinate(pendingGradingTab);
	}

	public void clickGradingHistoryTab() {
		utils.tapOnElementUsingCenterCordinate(gradingHistoryTab);
	}

	public void clickSlfHistoryTab() {
		utils.tapOnElementUsingCenterCordinate(slfHistoryTab);
	}

	// ========== PAGE HEADER ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Training Scheduled Lessons']")
	private WebElement pageHeader;

	// Methods
	public boolean isPageHeaderVisible() {
		return utils.isElementDisplayed(pageHeader, 1);
	}

	public String getPageHeaderText() {
		return utils.getElementText(pageHeader);
	}

	// ========== TABLE HEADERS ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Sch. Date']")
	private WebElement schDateHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Device']")
	private WebElement deviceHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Curriculum']")
	private WebElement curriculumHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Lesson']")
	private WebElement lessonHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Sector']")
	private WebElement sectorHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name ='Trainees']")
	private WebElement traineesHeader;

	// Methods
	public Map<String, String> assertScheduleHeadersVisibleAndGetText() {
		Map<String, String> headersTextMap = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(schDateHeader, 30), "'Sch. Date' header is not visible");
		headersTextMap.put("SchDateHeader", utils.getElementText(schDateHeader));

		Assert.assertTrue(utils.isElementDisplayed(deviceHeader, 1), "'Device' header is not visible");
		headersTextMap.put("DeviceHeader", utils.getElementText(deviceHeader));

		Assert.assertTrue(utils.isElementDisplayed(curriculumHeader, 1), "'Curriculum' header is not visible");
		headersTextMap.put("CurriculumHeader", utils.getElementText(curriculumHeader));

		Assert.assertTrue(utils.isElementDisplayed(lessonHeader, 1), "'Lesson' header is not visible");
		headersTextMap.put("LessonHeader", utils.getElementText(lessonHeader));

		Assert.assertTrue(utils.isElementDisplayed(sectorHeader, 1), "'Sector' header is not visible");
		headersTextMap.put("SectorHeader", utils.getElementText(sectorHeader));

		Assert.assertTrue(utils.isElementDisplayed(traineesHeader, 1), "'Trainees' header is not visible");
		headersTextMap.put("TraineesHeader", utils.getElementText(traineesHeader));

		return headersTextMap;
	}

	// ========== REFRESH BUTTON ==========
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Training Scheduled Lessons']/following::XCUIElementTypeOther[@name][1]")
	private WebElement refreshButton;

	// Methods
	public boolean isRefreshButtonVisible() {
		return utils.isElementDisplayed(refreshButton, 1);
	}

	public void tapRefreshButton() {
		utils.tapOnElementUsingCenterCordinate(refreshButton);
	}

	// ========== AFTER CLICKING ON TRAINEE BUTTON ==========
	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@name, 'Back')])[last()]")
	private WebElement backButton;

	@FindBy(xpath = "(//XCUIElementTypeOther[starts-with(@name, 'Grade')])[2]")
	private WebElement gradeButton;

	// Methods
	public boolean isBackButtonVisible() {
		return utils.isElementDisplayed(backButton, 1);
	}

	public void tapBackButton() {
		utils.tapOnElementUsingCenterCordinate(backButton);
	}

	public boolean isGradeButtonVisible() {
		return utils.isElementDisplayed(gradeButton, 1);
	}

	public void tapGradeButton() {
		utils.tapOnElementUsingCenterCordinate(gradeButton);
	}

	// ========== DYNAMIC ACTION ==========
	public boolean clickTraineesButton() {
		String curriculumName = TestDataClass.getProperty("curriculumName");
		String lessonName = TestDataClass.getProperty("lessonName");

		String anchorText = lessonName; // Used for scrolling logic

		String dynamicXpath = "//XCUIElementTypeStaticText[contains(@name,'" + curriculumName
				+ "')]/following::XCUIElementTypeStaticText[contains(@name,'" + lessonName
				+ "')]/ancestor::XCUIElementTypeOther[1]//XCUIElementTypeOther[contains(@name,'Trainees')]";

		String dynamicxpath1 = "(//XCUIElementTypeOther[contains(@name,'" + curriculumName + "')]"
				+ "/following::XCUIElementTypeOther[contains(@name,'" + lessonName + "')]"
				+ "/following::XCUIElementTypeOther[contains(@name,'Trainees')]"
				+ "/child::XCUIElementTypeOther[contains(@name,'Trainees')])[1]";
		return utils.findAndTapDynamicElementWithScroll(dynamicxpath1, anchorText, 10);
	}
}
