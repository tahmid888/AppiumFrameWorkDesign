package testappium.AppiumFrameworkDesign;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import testappium.pageObjects.ios.HomePage;
import testappium.utils.AppiumUtils;

import com.google.common.collect.ImmutableMap;
import org.openqa.selenium.remote.RemoteWebElement;

public class IOSBaseTest extends AppiumUtils{

	public IOSDriver driver;
	public AppiumDriverLocalService service;
	public HomePage homePage;
	
	
	@BeforeClass
	public void ConfigureAppium() throws MalformedURLException, URISyntaxException {

		// Set environment variables explicitly for Appium server
//		Map<String, String> environment = new java.util.HashMap<>();
//		environment.put("ANDROID_HOME", "/Users/tahamidulhaque/Library/Android/sdk");
//		environment.put("ANDROID_SDK_ROOT", "/Users/tahamidulhaque/Library/Android/sdk");
//		environment.put("PATH", System.getenv("PATH"));
//
//		String javaHome = System.getenv("JAVA_HOME");
//		if (javaHome != null) {
//		    environment.put("JAVA_HOME", javaHome);
//		}

		// Start the Appium Server programmatically
		service = new AppiumServiceBuilder()
				.withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723)
				// .withEnvironment(environment)
				.build();

		service.start();

		// Configure Device for IOS
		XCUITestOptions options = new XCUITestOptions();
		options.setDeviceName("iPhone 16 Pro");
		// options.setApp("/Users/tahamidulhaque/Downloads/UIKitCatalog.app");
		options.setApp("/Users/tahamidulhaque/Library/Developer/Xcode/DerivedData/UIKitCatalog-fpahlkcfkmpejdehkslyshmicnpx/Build/Products/Debug-iphonesimulator/UIKitCatalog.app");
		//options.setApp("/Users/tahamidulhaque/Downloads/Appium Workplaces/appium/src/test/java/resources/TestApp 3.app");

		options.setPlatformVersion("18.5");
		options.setWdaLaunchTimeout(Duration.ofSeconds(20));

		// Create Android driver
		driver = new IOSDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		homePage = new HomePage(driver);

	}

	@AfterClass
	public void tearDown() {
		driver.quit();
		service.stop();
	}
}
