package module11.actions;

import module11.utilities.BaseClass;
import module11.objectRepo.homePageObjects;

public class ActionKeywords extends BaseClass {

	public static void startBrowser() {
		openBrowser("Chrome");
	}

	public static void navigate() {
		openAUT();
	}

	public static void clickGmailLink() throws Exception {
		homePageObjects.ClickGmail();
		Thread.sleep(5000);
	}

	public static void quiting() {
		driver.quit();
	}

}
