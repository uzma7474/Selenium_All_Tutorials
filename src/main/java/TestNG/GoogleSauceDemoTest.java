package TestNG;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleSauceDemoTest {

	private WebDriver driver;
	private WebDriverWait wait;

	@BeforeMethod
	public void setUp() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	@Test
	public void searchSauceDemoAndOpenInNewTab() {

		// 1. Open Google
		driver.get("https://www.google.com");

		// 2. Wait until Google search box is visible
		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));

		// 3. Search for Sauce Demo
		searchBox.sendKeys("sauce demo");

		searchBox.sendKeys(Keys.ENTER);

		// 4. Wait for SauceDemo search result
		WebElement sauceDemoLink = wait
				.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Sauce Labs")));

		// 5. Store current Google tab/window
		String parentWindow = driver.getWindowHandle();

		// 6. Open search result in a new tab
		String originalUrl = sauceDemoLink.getAttribute("href");

		driver.switchTo().newWindow(WindowType.TAB);

		// 7. Navigate to SauceDemo URL in the new tab
		driver.get(originalUrl);

		// 8. Wait until SauceDemo page is loaded
		wait.until(ExpectedConditions.urlContains("saucedemo.com"));

		// 9. Verify SauceDemo page
		Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"), "SauceDemo page was not opened");

		System.out.println("Parent Window : " + parentWindow);
		System.out.println("Current Window: " + driver.getWindowHandle());
		System.out.println("Current URL   : " + driver.getCurrentUrl());
		System.out.println("Page Title    : " + driver.getTitle());
	}

	@AfterMethod
	public void tearDown() {

		if (driver != null) {
			driver.quit();
		}
	}
}
