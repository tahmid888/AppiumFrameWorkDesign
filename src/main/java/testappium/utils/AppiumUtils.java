package testappium.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public abstract class AppiumUtils {
	
	public AppiumDriverLocalService service;

	public Double getFormattedAmount(String amount) {
		Double price = Double.parseDouble(amount.substring(1));
		return price;

	}
	
	
	public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
		//System.getProperty("user.dir")+"//src//test//java//org//rahulshettyacademy//testData//eCommerce.json"
		        // conver json file content to json string
		        String jsonContent = FileUtils.readFileToString(new File(jsonFilePath),StandardCharsets.UTF_8);

		        ObjectMapper mapper = new ObjectMapper();
		        List<HashMap<String, String>> data = mapper.readValue(jsonContent,
		                new TypeReference<List<HashMap<String, String>>>() {
		                });

		        return data;

		    }
	
	// server start
	public AppiumDriverLocalService startAppiumServer(String ipAddress,int port)
    {
		// Set environment variables explicitly for Appium server
				Map<String, String> environment = new java.util.HashMap<>();
				environment.put("ANDROID_HOME", "/Users/tahamidulhaque/Library/Android/sdk");
				environment.put("ANDROID_SDK_ROOT", "/Users/tahamidulhaque/Library/Android/sdk");
				environment.put("PATH", System.getenv("PATH"));

				String javaHome = System.getenv("JAVA_HOME");
				if (javaHome != null) {
				    environment.put("JAVA_HOME", javaHome);
				}
		service = new AppiumServiceBuilder()
		.withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js"))
		.withIPAddress("127.0.0.1")
		.usingPort(4723)
		.withEnvironment(environment)
		.build();

service.start();

return service;
    }
	
	


	public void waitForElementToAppear(WebElement ele, AppiumDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains((ele), "text", "Cart"));
	}
	
	
	public String getScreenshotPath(String testCaseName, AppiumDriver driver) throws IOException
    {
        File source = driver.getScreenshotAs(OutputType.FILE);
        String destinationFile = System.getProperty("user.dir")+"//reports"+testCaseName+".png";
        FileUtils.copyFile(source, new File(destinationFile));
        return destinationFile;
        //1. capture and place in folder //2. extent report pick file and attach to report



    }

}