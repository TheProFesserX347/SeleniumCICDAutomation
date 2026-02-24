package utility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

	public static String getScreenshot(String screenshotName, WebDriver driver) throws IOException {
		File screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String destinationPath = System.getProperty("user.dir") + "\\Screenshot\\" + screenshotName + ".png";
		File destination = new File(destinationPath);
		FileUtils.copyFile(screenShot, destination);
		return destinationPath;
	}
}