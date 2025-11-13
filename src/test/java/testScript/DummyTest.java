package testScript;

import org.testng.annotations.Test;

import flows.GradingFlow;
import pageObjectRepo.GradingModule;
import pageObjectRepo.GradingPage;
import pageObjectRepo.OverAllOutComePage;
import pageObjectRepo.RHSGradingCompletePage;
import pageObjectRepo.TraineeGradingPage;

public class DummyTest extends GradingFlow {
	@Test
	public void test() throws InterruptedException {
		GradingPage gradingPage = new GradingPage(driver);
		TraineeGradingPage traineeGradingPage = new TraineeGradingPage(driver);
		GradingModule gradingModule = new GradingModule(driver);
		OverAllOutComePage overAllOutComePage = new OverAllOutComePage(driver);
		RHSGradingCompletePage rhsGradingCompletePage = new RHSGradingCompletePage(driver);
		gradingPage.assertScheduleHeadersVisibleAndGetText();
		gradingPage.clickTraineesButton();
		gradingPage.tapGradeButton();
		traineeGradingPage.getAllLabelsTextAndAssertVisibility();
//		traineeGradingPage.enterRegistrationNo("ABHIS");
//		traineeGradingPage.tapSeatOccupiedDropdown();
//		traineeGradingPage.tapTypeOfCheckDropdown();
//		traineeGradingPage.tapAeroplaneTypeDropdown();
//		traineeGradingPage.tapDayLabel();
		traineeGradingPage.selectCrewStatus("Trainee PIC");
		Thread.sleep(5000);
//		traineeGradingPage.tapNextButton();
//		gradingModule.tapFlightPreparationPanel();
//		Thread.sleep(20000);
//		gradingModule.tapTakeOffsPanel();
//		Thread.sleep(20000);
//		gradingModule.tapFlightManoeuvresPanel();
//		Thread.sleep(20000);
//		gradingModule.tapNormalAbnormalSystemsPanel();
//		Thread.sleep(20000);
//		gradingModule.tapEmergencyProceduresPanel();
//		Thread.sleep(20000);
//		gradingModule.tapIlsApproachPanel();
//		Thread.sleep(20000);
//		gradingModule.tapMissedApproachPanel();
//		Thread.sleep(20000);
//		gradingModule.tapLandingPanel();
//		Thread.sleep(20000);
//		gradingModule.tapLowVisibilityOpsPanel();
//		Thread.sleep(20000);
//		gradingModule.tapNextButton();
//		Thread.sleep(10000);
//		overAllOutComePage.test1();
//		overAllOutComePage.enterCommentForDelay("Test");
//		overAllOutComePage.tapSubmitCommentForDelayPopUp();
//		Thread.sleep(5000);
//		overAllOutComePage.tapNextPreview();
//		overAllOutComePage.tapSubmitInstructorAcknowledgement();
//		Thread.sleep(5000);
//		rhsGradingCompletePage.signLikeTheImageOnSignatureTextField();
	}

}
