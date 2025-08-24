package allureReports;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;

@Listeners({AllureListener.class})
public class Tests extends BaseClass {
	//AFTER RUNNING TEST, TO SEE REPORT... Right-Click "allure-results" folder properties.. then open the location and type cmd into file explore URL..
	//the command prompt will open... type "allure serve" and run it (without the quotation marks)
	
//	public WebDriver driver;
	
	@BeforeClass
	public void setup() throws InterruptedException {

//		BaseClass bs = new BaseClass();
//		bs.initialize_driver();
		initialize_driver();//extended BaseClass so dont use line 28+29 anymore
		
//		ChromeOptions options = new ChromeOptions();
//        // Disable Chrome's password manager
//        Map<String, Object> prefs = new HashMap<>();
//        prefs.put("credentials_enable_service", false);
//        prefs.put("profile.password_manager_enabled", false);
//
//        options.setExperimentalOption("prefs", prefs);
//        options.addArguments("--disable-notifications");
//		
//		
//		System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
//		driver = new ChromeDriver(options);
//		driver.manage().deleteAllCookies();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(2000);
//		driver.get("https://www.saucedemo.com/");
		//use BaseClass.getDriver()
		getDriver().get("https://www.saucedemo.com/");
	}
	
	
	
	
	@Test(priority =1)
	@Description("Verify Logo presence on Home Page")
	@Epic("EP001")
	@Feature("Feature1: Logo")
	@Story("Story: Logo Presence")
	@Step("Verify logo presence")
	@Severity(SeverityLevel.MINOR)
	public void logoPresence() {
		String swagLogo = driver.getTitle();
//				driver.findElement(By.linkText("Swag Labs"));
		String expectedText = "Swag Labs";
		Assert.assertEquals(swagLogo, expectedText, "Page title Not found");

	}

	@Test(priority =2)
	@Description("Verify Logo presence on Home Page")
	@Epic("EP001")
	@Feature("Feature2: Login")
	@Story("Story: Valid Login")
	@Step("Verify Login")
	@Severity(SeverityLevel.BLOCKER)
	public void loginTest() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
//		driver.switchTo().alert().accept();
		Assert.assertEquals(driver.getTitle(), "BlahBlahTitlePurposeFailLine83", "Title and string after login doesn't match");
	}
	
	@Test(priority =3)
	@Description("Verify user registration.....")
	@Epic("EP001")
	@Feature("Feature3: registration")
	@Story("Story: user registration")
	@Severity(SeverityLevel.NORMAL)
	public void registrationTest() {
		throw new SkipException("Skipping this Test");
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	
}
