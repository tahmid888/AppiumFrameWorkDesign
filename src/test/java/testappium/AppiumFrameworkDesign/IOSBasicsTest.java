package testappium.AppiumFrameworkDesign;

import org.openqa.selenium.By;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import testappium.pageObjects.ios.AlertViews;

public class IOSBasicsTest extends IOSBaseTest {

	@Test
	public void IOSBasicsTest() {

		AlertViews alertViews = homePage.selectAlertViews();
		alertViews.fillTextLabel("hello");
		String actualMessage = alertViews.getConfirmMessage();
		AssertJUnit.assertEquals(actualMessage, "A message should be a short, complete sentence.");

	}
}
