package pageObjectRepo;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class OverAllOutComePage {
	// ========== DRIVER & UTILS ==========
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public OverAllOutComePage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

	// Static Texts
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'OVERALL ASSESSMENT')]")
	private WebElement overallAssessmentStaticText;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='GRADE']")
	private WebElement gradeStaticText;
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='PASS']")
	private WebElement passStaticText;
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='FAIL']")
	private WebElement failStaticText;
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='ADDITIONAL COMMENTS']")
	private WebElement additionalCommentStaticText;
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'characters remaining')]")
	private WebElement charactersRemainingStaticText;
	@FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Qualification')]")
	private WebElement qualificationStaticText;

	public Map<String, String> assertOverallAssessmentElementsVisibleAndGetText() {
		Map<String, String> assessmentTexts = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(overallAssessmentStaticText, 10),
				"'Overall Assessment' static text is not visible");
		assessmentTexts.put("OverallAssessment", utils.getElementText(overallAssessmentStaticText));

		Assert.assertTrue(utils.isElementDisplayed(gradeStaticText, 1), "'Grade' static text is not visible");
		assessmentTexts.put("Grade", utils.getElementText(gradeStaticText));

		Assert.assertTrue(utils.isElementDisplayed(passStaticText, 1), "'Pass' static text is not visible");
		assessmentTexts.put("Pass", utils.getElementText(passStaticText));

		Assert.assertTrue(utils.isElementDisplayed(failStaticText, 1), "'Fail' static text is not visible");
		assessmentTexts.put("Fail", utils.getElementText(failStaticText));

		Assert.assertTrue(utils.isElementDisplayed(additionalCommentStaticText, 1),
				"'Additional Comments' static text is not visible");
		assessmentTexts.put("AdditionalComments", utils.getElementText(additionalCommentStaticText));

		Assert.assertTrue(utils.isElementDisplayed(charactersRemainingStaticText, 1),
				"'Characters Remaining' static text is not visible");
		assessmentTexts.put("CharactersRemaining", utils.getElementText(charactersRemainingStaticText));

		Assert.assertTrue(utils.isElementDisplayed(qualificationStaticText, 1),
				"'Qualification' static text is not visible");
		assessmentTexts.put("Qualification", utils.getElementText(qualificationStaticText));

		return assessmentTexts;
	}

	// Selection of radio button Pass / Fail Options
	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@value,'radio button')])[1]")
	private WebElement radioButtonPass;

	@FindBy(xpath = "(//XCUIElementTypeOther[contains(@value,'radio button')])[2]")
	private WebElement radioButtonFail;

	// Methods
	public boolean isRadioButtonPassSelected() {
		String value = utils.getAttribute(radioButtonPass, "value");
		return "1".equals(value) || "true".equalsIgnoreCase(value);
	}

	@FindBy(xpath = "//XCUIElementTypeOther[@value='radio button, checked']")
	private WebElement checkedRadioButton;

	public boolean isCheckedRadioButtonSelected() {
		String value = utils.getAttribute(checkedRadioButton, "value");
		return "radio button, checked".equalsIgnoreCase(value);
	}

	public boolean isRadioButtonFailSelected() {
		String value = utils.getAttribute(radioButtonFail, "value");
		return "1".equals(value) || "true".equalsIgnoreCase(value);
	}

	public void tapRadioButtonPass() {
		utils.tapOnElementUsingCenterCordinate(radioButtonPass);
	}

	public void tapRadioButtonFail() {
		utils.tapOnElementUsingCenterCordinate(radioButtonFail);
	}

	// Static Fields After Scroll Action
	@FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'OVERALL ASSESSMENT PASS')]/preceding-sibling::XCUIElementTypeOther[contains(@name,'OVERALL COMPETENCY GRADING')]/child::XCUIElementTypeOther/child::XCUIElementTypeOther[1]")
	private WebElement overallCompetencyGrading;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Select']")
	private WebElement selectQualification;
	@FindBy(xpath = "//XCUIElementTypeOther/child::XCUIElementTypeTextView")
	private WebElement addComment;

	public Map<String, String> assertOverallCompetencyElementsVisibleAndGetText() {
		Map<String, String> competencyTexts = new HashMap<>();

		Assert.assertTrue(utils.isElementDisplayed(overallCompetencyGrading, 2),
				"'Overall Competency Grading' element is not visible");
		competencyTexts.put("OverallCompetencyGrading", utils.getElementText(overallCompetencyGrading));

		Assert.assertTrue(utils.isElementDisplayed(selectQualification, 1),
				"'Select Qualification' element is not visible");
		competencyTexts.put("SelectQualification", utils.getElementText(selectQualification));

		Assert.assertTrue(utils.isElementDisplayed(addComment, 1), "'Add Comment' text area is not visible");
		competencyTexts.put("AddComment", utils.getElementText(addComment));

		return competencyTexts;
	}

	// Pop ups
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Please select qualification']")
	private WebElement pleaseSelectQualificationPopUp;

	@FindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
	private WebElement popUpOkButton;

	public void tapPopUpOkButton() {
		utils.tapOnElementUsingCenterCordinate(popUpOkButton);
	}

	public boolean isPleaseSelectQualificationPopUpVisible() {
		return utils.isElementDisplayed(pleaseSelectQualificationPopUp, 1);
	}

	public String getPleaseSelectQualificationPopUpText() {
		return utils.getElementText(pleaseSelectQualificationPopUp);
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

	// Preview Pop Up
	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Preview']")
	private WebElement previewHeader;

	@FindBy(xpath = "//XCUIElementTypeStaticText[@name='Preview']/following-sibling:: XCUIElementTypeOther")
	private WebElement xIconPreview;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Next']")
	private WebElement nextPreview;

	@FindBy(xpath = "//XCUIElementTypeOther[@name='Cancel']")
	private WebElement cancelPreview;

	// Methods
	public boolean isPreviewHeaderVisible() {
		return utils.isElementDisplayed(previewHeader, 2);
	}

	public void tapXIconPreview() {
		utils.tapOnElementUsingCenterCordinate(xIconPreview);
	}

	public void tapNextPreview() {
		utils.tapOnElementUsingCenterCordinate(nextPreview);
	}

	public void tapCancelPreview() {
		utils.tapOnElementUsingCenterCordinate(cancelPreview);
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
	@FindBy(xpath ="//XCUIElementTypeOther[@name='Save and Next']")
	private WebElement ele;
	public void test1() {
		utils.tapOnElementUsingCenterCordinate(ele);
	}

}
