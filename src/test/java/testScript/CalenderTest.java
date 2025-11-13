package testScript;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObjectRepo.CalenderPage;

public class CalenderTest extends BaseClass {

	@Test(groups = "calendar")
	public void clickOnGradingAssesementUnderHumburgerButton() {
		logInfo("Navigating to Humburger Button and clicking on Grading and Assesement.");

		CalenderPage calender = new CalenderPage(driver);

		logInfo("Clicking on Day, Week, and Month view buttons.");
		calender.tapDayButton();
		calender.tapWeekButton();
		calender.tapForwardArrow();
		calender.tapBackwardArrow();
		calender.tapMonthButton();
		calender.tapTodayButton();
		calender.tapYearButton();

		logInfo("Clicking on first event day and closing event pop-up.");
		calender.tapFirstEventDay();

		// Explicit wait (if possible, add a getter for closeButton or use
		// utils.waitForElement)
		// wait.until(ExpectedConditions.visibilityOf(calender.getCloseButton()));
		calender.tapCloseButton();

		calender.tapFirstEventDay();
		calender.tapProceedToGradingButton();

		// Example assertion: verify "Proceed to Grading" caused expected
		// navigation/change
		// Assert.assertTrue(someElementAfterGrading.isDisplayed(), "Grading process
		// failed.");

		logInfo("Grading assessment flow completed successfully.");
	}
}
