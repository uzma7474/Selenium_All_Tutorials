package Interview;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Infosys_coding {

	// Launch Chrome Browser
	static WebDriver driver = new ChromeDriver();
	
    static WebDriverWait   wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	public Infosys_coding() {

	}

	// Problem Statement : Go to google in search bar search sauce demo. This will
	// open in new tab

	public static void searchSauceDemoAndOpenResultInNewTab() {

		driver.get("https://www.google.com");

		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));

		searchBox.sendKeys("sauce demo");
		searchBox.sendKeys(Keys.ENTER);

		WebElement sauceDemoLink = wait
				.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Sauce Labs")));

		// Store Google tab
		String parentWindow = driver.getWindowHandle();

		// Force link to open in a new tab
		((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('target','_blank');",
				sauceDemoLink);

		// Click result
		sauceDemoLink.click();

		// Wait for new tab
		wait.until(driver -> driver.getWindowHandles().size() > 1);

		// Get all windows
		Set<String> windows = driver.getWindowHandles();

		// Switch to new tab
		for (String window : windows) {

			if (!window.equals(parentWindow)) {

				driver.switchTo().window(window);

				break;
			}
		}

		// Wait for SauceDemo
		wait.until(ExpectedConditions.urlContains("saucedemo.com"));

	
		System.out.println("SauceDemo opened in new tab");
		System.out.println("URL: " + driver.getCurrentUrl());
	}

	public static void main(String[] args) {
		searchSauceDemoAndOpenResultInNewTab();

	}

}


/*
 
 import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GoogleSauceDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            // 1. Open Google
            driver.get("https://www.google.com");
            driver.manage().window().maximize();

            // 2. Find Google search box
            WebElement searchBox = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.name("q")
                    )
            );

            // 3. Search Sauce Demo
            searchBox.sendKeys("sauce demo");

            // 4. Select suggestion
            searchBox.sendKeys(Keys.ARROW_DOWN);
            searchBox.sendKeys(Keys.ENTER);

            // 5. Handle Google CAPTCHA if it appears
            if (driver.getCurrentUrl().contains("/sorry/")) {

                System.out.println(
                        "Google verification detected. " +
                        "Please complete it manually."
                );

                WebDriverWait captchaWait =
                        new WebDriverWait(
                                driver,
                                Duration.ofMinutes(2)
                        );

                captchaWait.until(
                        d -> !d.getCurrentUrl().contains("/sorry/")
                );
            }

            // 6. Wait for search results
            wait.until(
                    ExpectedConditions.urlContains("google.com/search")
            );

            // 7. Locate Sauce Demo result
            WebElement sauceDemoLink = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath(
                                    "//a[contains(@href,'saucedemo.com')]"
                            )
                    )
            );

            // Get the URL
            String sauceDemoUrl =
                    sauceDemoLink.getAttribute("href");

            System.out.println(
                    "Sauce Demo URL: " + sauceDemoUrl
            );

            // 8. Open a NEW TAB using Selenium 4
            driver.switchTo().newWindow(
                    org.openqa.selenium.WindowType.TAB
            );

            // 9. Navigate to Sauce Demo in the new tab
            driver.get(sauceDemoUrl);

            // 10. Wait for Sauce Demo
            wait.until(
                    ExpectedConditions.urlContains(
                            "saucedemo.com"
                    )
            );

            System.out.println(
                    "New tab URL: " + driver.getCurrentUrl()
            );

            System.out.println(
                    "Page title: " + driver.getTitle()
            );

        } finally {

            // driver.quit();
        }
    }
}
 
 
 */

