package testScript;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import flows.GradingFlow;
import pageObjectRepo.GradingPage;

public class ClickOnGradeButtonTest extends GradingFlow {

	@Test
	public void test() throws InterruptedException {
		GradingPage gradingPage = new GradingPage(driver);
		gradingPage.assertScheduleHeadersVisibleAndGetText();
		boolean result = gradingPage.clickTraineesButton();
		Assert.assertTrue(result, "Should click trainees button for curriculum and lesson.");
		gradingPage.tapGradeButton();
	}
}
