package Interview;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GoogleSauceDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		try {

			// =====================================================
			// 1. Open Google
			// =====================================================

			driver.get("https://www.google.com");

			driver.manage().window().maximize();

			System.out.println("Google opened.");
			System.out.println("Current URL: " + driver.getCurrentUrl());

			// =====================================================
			// 2. Locate Google search box
			// =====================================================

			WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.name("q")));

			// =====================================================
			// 3. Enter search text
			// =====================================================

			searchBox.sendKeys("sauce demo");

			System.out.println("Entered: sauce demo");

			// =====================================================
			// 4. Wait for Google suggestions
			// =====================================================

			try {

				wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul[role='listbox']")));

				System.out.println("Google suggestions displayed.");

			} catch (Exception e) {

				System.out.println("Suggestion dropdown not detected.");
			}

			// =====================================================
			// 5. Select suggestion
			// =====================================================

			searchBox.sendKeys(Keys.ARROW_DOWN);
			searchBox.sendKeys(Keys.ENTER);

			System.out.println("Selected Google suggestion.");

			// =====================================================
			// 6. IMPORTANT:
			// Wait for navigation to complete
			// =====================================================

			Thread.sleep(2000);

			System.out.println("URL after search: " + driver.getCurrentUrl());

			// =====================================================
			// 7. Check for Google's /sorry/ page
			// =====================================================

			if (driver.getCurrentUrl().contains("/sorry/")) {

				System.out.println();
				System.out.println("==========================================");
				System.out.println("GOOGLE HUMAN VERIFICATION DETECTED");
				System.out.println("Please complete the verification manually.");
				System.out.println("==========================================");

				// Wait maximum 2 minutes
				WebDriverWait captchaWait = new WebDriverWait(driver, Duration.ofMinutes(2));

				captchaWait.until(d -> {

					String currentUrl = d.getCurrentUrl();

					System.out.println("Waiting for verification...");

					return !currentUrl.contains("/sorry/");
				});

				System.out.println("Google verification completed.");
			}

			// =====================================================
			// 8. Verify that /sorry/ page is gone
			// =====================================================

			String currentUrl = driver.getCurrentUrl();

			if (currentUrl.contains("/sorry/")) {

				throw new RuntimeException("Google CAPTCHA was not completed.");
			}

			// =====================================================
			// 9. Wait for actual Google search results
			// =====================================================

			wait.until(d -> {

				String url = d.getCurrentUrl();

				return url.contains("google.com/search") && !url.contains("/sorry/");
			});

			System.out.println();
			System.out.println("Actual Google search results loaded.");

			System.out.println("Search URL: " + driver.getCurrentUrl());

			// =====================================================
			// 10. Locate Sauce Demo result
			// =====================================================

			By sauceDemoLocator = By.xpath("//a[.//h3[contains(" + "translate(normalize-space(.),"
					+ "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," + "'abcdefghijklmnopqrstuvwxyz')," + "'sauce demo')]]");

			WebElement sauceDemoLink = wait.until(ExpectedConditions.presenceOfElementLocated(sauceDemoLocator));

			System.out.println("Sauce Demo result found.");

			// =====================================================
			// 11. Get result URL
			// =====================================================

			String sauceDemoUrl = sauceDemoLink.getAttribute("href");

			System.out.println("Sauce Demo URL: " + sauceDemoUrl);

			// =====================================================
			// 12. Store original tab
			// =====================================================

			String originalTab = driver.getWindowHandle();

			// =====================================================
			// 13. Open Sauce Demo in new tab
			// =====================================================

			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript("window.open(arguments[0], '_blank');", sauceDemoUrl);

			System.out.println("Sauce Demo opened in new tab.");

			// =====================================================
			// 14. Wait for second tab
			// =====================================================

			wait.until(ExpectedConditions.numberOfWindowsToBe(2));

			// =====================================================
			// 15. Switch to new tab
			// =====================================================

			Set<String> allTabs = driver.getWindowHandles();

			for (String tab : allTabs) {

				if (!tab.equals(originalTab)) {

					driver.switchTo().window(tab);

					break;
				}
			}

			// =====================================================
			// 16. Wait for Sauce Demo
			// =====================================================

			wait.until(ExpectedConditions.urlContains("saucedemo.com"));

			// =====================================================
			// 17. Final validation
			// =====================================================

			System.out.println();
			System.out.println("==========================================");

			System.out.println("TEST PASSED");

			System.out.println("Current URL: " + driver.getCurrentUrl());

			System.out.println("Page Title: " + driver.getTitle());

			System.out.println("==========================================");

		} catch (Exception e) {

			System.out.println();
			System.out.println("==========================================");

			System.out.println("TEST FAILED");

			System.out.println("Current URL: " + driver.getCurrentUrl());

			System.out.println("==========================================");

			e.printStackTrace();

		} finally {

			// Uncomment when you don't need the browser
			// to remain open for debugging.

			// driver.quit();

			System.out.println("Test execution completed.");
		}
	}
}