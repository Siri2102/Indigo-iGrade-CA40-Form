package pageObjectRepo;

import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilities.AppiumUtils;

public class RHSTrainingPage {
	private final AppiumDriver driver;
	private final AppiumUtils utils;

	/**
	 * Constructor to initialize elements and utils.
	 * 
	 * @param driver AppiumDriver instance
	 */
	public RHSTrainingPage(AppiumDriver driver) {
		this.driver = driver;
		this.utils = new AppiumUtils(driver);
		PageFactory.initElements(driver, this);
	}

}
