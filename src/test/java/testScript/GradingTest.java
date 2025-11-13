package testScript;

import org.testng.AssertJUnit;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import flows.GradingFlow;
import pageObjectRepo.GradingPage;
import utilities.TestDataClass;

public class GradingTest extends GradingFlow {

	GradingPage gradingPage;

	@BeforeClass
	public void setUpPageObjects() {
		gradingPage = new GradingPage(driver); // Driver from BaseClass
	}

	@Test(priority = 1, description = "Verify user can see the table contents")
	public void verifyContentsInTheTable() {
		logInfo("Verifying grading table is visible...");
		gradingPage.assertScheduleHeadersVisibleAndGetText();
	}

	@Test(priority = 2)
	public void selectCurriculumAndLessonTest() {
		gradingPage.tapRefreshButton();
		String curriculumName = TestDataClass.getProperty("curriculumName");
		String lessonName = TestDataClass.getProperty("lessonName");

		logInfo("Curriculum from property: " + curriculumName);
		logInfo("Lesson from property: " + lessonName);

		boolean result = gradingPage.clickTraineesButton();
		AssertJUnit.assertTrue(result);

		// TODO: Replace Thread.sleep with proper wait if applicable
	}
}
