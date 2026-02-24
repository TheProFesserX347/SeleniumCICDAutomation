package seleniumEndToEnd;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserDefaultBase {

	public WebDriver driver;
	public LoginPage loginPage;
	public Map<String, Object> prefs = new HashMap<>();

	public WebDriver driverInitialise() throws IOException {
		Properties properties = new Properties();
		FileInputStream fileInput = new FileInputStream(System.getProperty("user.dir") + "\\GlobalData.properties");
		properties.load(fileInput);
		String browserName = System.getProperty("browser") != null ? System.getProperty("browser")
				: properties.getProperty("browser");
		boolean headless = Boolean.parseBoolean(System.getProperty("headless") != null ? System.getProperty("headless")
				: properties.getProperty("headless", "false"));

		if (browserName.equalsIgnoreCase("chrome")) {

			WebDriverManager.chromedriver().setup();
			prefs.put("credentials_enable_service", false);
			prefs.put("autofill.profile_enabled", false);
			prefs.put("profile.password_manager_enabled", false);

			ChromeOptions chromeOptions = new ChromeOptions();
			chromeOptions.addArguments("--guest");
			chromeOptions.setAcceptInsecureCerts(true);
			chromeOptions.setExperimentalOption("prefs", prefs);
			if (headless) {
				chromeOptions.addArguments("--headless=new");
				chromeOptions.addArguments("--window-size=1920,1080");
				chromeOptions.addArguments("--no-sandbox");
			    chromeOptions.addArguments("--disable-dev-shm-usage");
			}
			chromeOptions.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
			driver = new ChromeDriver(chromeOptions);
		}

		else if (browserName.equalsIgnoreCase("edge")) {
			
			WebDriverManager.edgedriver().setup();
			prefs.put("autofill.profile_enabled", false);
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			
			EdgeOptions edgeOptions = new EdgeOptions();
			edgeOptions.addArguments("--guest");
			edgeOptions.setAcceptInsecureCerts(true);
			edgeOptions.setExperimentalOption("prefs", prefs);
			if (headless) {
				edgeOptions.addArguments("--headless=new");
				edgeOptions.addArguments("--window-size=1920,1080");
				edgeOptions.addArguments("--no-sandbox");
			    edgeOptions.addArguments("--disable-dev-shm-usage");
			}
			edgeOptions.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
			driver = new EdgeDriver(edgeOptions);
		}

		else if (browserName.equalsIgnoreCase("firefox")) {
			
			WebDriverManager.firefoxdriver().setup();
			
			FirefoxOptions firefoxOptions = new FirefoxOptions();
			firefoxOptions.addArguments("-private");
			firefoxOptions.setAcceptInsecureCerts(true);
			if (headless) {
	            firefoxOptions.addArguments("-headless");
	            firefoxOptions.addArguments("--width=1920");
	            firefoxOptions.addArguments("--height=1080");
	            firefoxOptions.addPreference("layout.css.devPixelsPerPx", "1.0");
	        }
			firefoxOptions.addPreference("signon.rememberSignons", false);
			firefoxOptions.addPreference("browser.formfill.enable", false);
			firefoxOptions.addPreference("signon.autofillForms", false);
			firefoxOptions.addPreference("signon.formlessCapture.enabled", false);
			firefoxOptions.addPreference("browser.urlbar.autocomplete.enabled", false);

			driver = new FirefoxDriver(firefoxOptions);
		}
		if(!headless) {
		    driver.manage().window().maximize();
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		return driver;
	}

	@BeforeClass
	public LoginPage navigateToUrl() throws IOException {
		driver = driverInitialise();
		loginPage = new LoginPage(driver);
		loginPage.goToUrl();
		return loginPage;
	}

	@AfterClass
	public void driverShutDown() {
		driver.quit();
	}
}