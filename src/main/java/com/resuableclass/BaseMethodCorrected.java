package com.resuableclass;

import java.io.File;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * IMPROVEMENTS MADE: 1. ThreadLocal WebDriver for thread-safe parallel
 * execution 2. Consolidated explicit wait methods (single method, not
 * overloaded) 3. Methods return values instead of printing to console 4. Proper
 * exception handling with specific error messages 5. Screenshot directory
 * auto-creation 6. Consistent method naming (camelCase) 7. Removed Robot class
 * (unreliable in headless/remote) 8. Added logging for debugging 9. Proper
 * waits before interactions 10. Documentation and better code organization
 */
public abstract class BaseMethodCorrected {

	public static WebDriver driver;
	// ThreadLocal for thread-safe WebDriver management
	private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
	private static final Logger logger = Logger.getLogger(BaseClass.class.getName());

	// Default timeouts
	private static final int IMPLICIT_WAIT = 10;
	private static final int EXPLICIT_WAIT = 30;
	private static final String SCREENSHOT_DIR = "./ScreenShots/";

	/**
	 * Get WebDriver instance (thread-safe)
	 */
	protected static WebDriver getDriver() {
		return driverThreadLocal.get();
	}

	/**
	 * Set WebDriver instance (thread-safe)
	 */
	protected static void setDriver(WebDriver driver) {
		driverThreadLocal.set(driver);
	}

	/**
	 * Launch browser with thread-safety
	 */
	protected static WebDriver launchBrowser(String browserName) {
		try {
			WebDriver driver = null;

			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else {
				throw new IllegalArgumentException("Unsupported browser: " + browserName);
			}

			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));

			setDriver(driver);
			logger.info("Browser launched successfully: " + browserName);
			return driver;

		} catch (Exception e) {
			logger.severe("Error launching browser: " + e.getMessage());
			Assert.fail("Error: Failed to launch browser - " + e.getMessage());
			return null;
		}
	}

	/**
	 * Navigate to URL
	 */
	protected static void launchUrl(String url) {
		try {
			if (getDriver() == null) {
				throw new RuntimeException("WebDriver is not initialized");
			}
			getDriver().navigate().to(url);
			logger.info("Navigated to: " + url);
		} catch (Exception e) {
			logger.severe("Error navigating to URL: " + e.getMessage());
			Assert.fail("Error: Failed to navigate to URL - " + url);
		}
	}

	/**
	 * Clear and input text with explicit wait
	 */
	protected static void inputPassing(WebElement element, String value) {
		try {
			waitForElementToBeClickable(element, EXPLICIT_WAIT);
			element.clear();
			element.sendKeys(value);
			logger.info("Input passed successfully");
		} catch (Exception e) {
			logger.severe("Error passing input: " + e.getMessage());
			Assert.fail("Error: Failed to pass input - " + e.getMessage());
		}
	}

	/**
	 * Click element with explicit wait
	 */
	protected static void elementClick(WebElement element) {
		try {
			waitForElementToBeClickable(element, EXPLICIT_WAIT);
			element.click();
			logger.info("Element clicked successfully");
		} catch (Exception e) {
			logger.severe("Error clicking element: " + e.getMessage());
			Assert.fail("Error: Failed to click element - " + e.getMessage());
		}
	}

	/**
	 * Get page title (returns value)
	 */
	protected static String getPageTitle() {
		try {
			String title = getDriver().getTitle();
			logger.info("Page title: " + title);
			return title;
		} catch (Exception e) {
			logger.severe("Error getting page title: " + e.getMessage());
			Assert.fail("Error: Failed to get page title");
			return null;
		}
	}

	/**
	 * Get current URL (returns value)
	 */
	protected static String getPageUrl() {
		try {
			String url = getDriver().getCurrentUrl();
			logger.info("Current URL: " + url);
			return url;
		} catch (Exception e) {
			logger.severe("Error getting URL: " + e.getMessage());
			Assert.fail("Error: Failed to get current URL");
			return null;
		}
	}

	/**
	 * Get element text (returns value)
	 */
	protected static String getElementText(WebElement element) {
		try {
			waitForElementVisibility(element, EXPLICIT_WAIT);
			String text = element.getText();
			logger.info("Element text: " + text);
			return text;
		} catch (Exception e) {
			logger.severe("Error getting element text: " + e.getMessage());
			Assert.fail("Error: Failed to get element text");
			return null;
		}
	}

	/**
	 * Close current window
	 */
	protected static void closeBrowser() {
		try {
			if (getDriver() != null) {
				getDriver().close();
				logger.info("Browser window closed");
			}
		} catch (Exception e) {
			logger.severe("Error closing browser: " + e.getMessage());
			Assert.fail("Error: Failed to close browser");
		}
	}

	/**
	 * Quit all browser windows
	 */
	protected static void quitBrowser() {
		try {
			if (getDriver() != null) {
				getDriver().quit();
				driverThreadLocal.remove();
				logger.info("Browser quit successfully");
			}
		} catch (Exception e) {
			logger.severe("Error quitting browser: " + e.getMessage());
			Assert.fail("Error: Failed to quit browser");
		}
	}

	/**
	 * Check if element is displayed (returns boolean)
	 */
	protected static boolean isElementDisplayed(WebElement element) {
		try {
			boolean displayed = element.isDisplayed();
			logger.info("Element displayed: " + displayed);
			return displayed;
		} catch (Exception e) {
			logger.warning("Error checking if element is displayed: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Check if element is enabled (returns boolean)
	 */
	protected static boolean isElementEnabled(WebElement element) {
		try {
			boolean enabled = element.isEnabled();
			logger.info("Element enabled: " + enabled);
			return enabled;
		} catch (Exception e) {
			logger.warning("Error checking if element is enabled: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Check if element is selected (returns boolean)
	 */
	protected static boolean isElementSelected(WebElement element) {
		try {
			boolean selected = element.isSelected();
			logger.info("Element selected: " + selected);
			return selected;
		} catch (Exception e) {
			logger.warning("Error checking if element is selected: " + e.getMessage());
			return false;
		}
	}

	/**
	 * CONSOLIDATED EXPLICIT WAIT METHOD Handles all wait scenarios with single
	 * method
	 */
	protected static void waitForElement(WebElement element, int seconds, String waitCondition) {
		try {
			WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(seconds));

			if (waitCondition.equalsIgnoreCase("visible")) {
				wait.until(ExpectedConditions.visibilityOf(element));
			} else if (waitCondition.equalsIgnoreCase("clickable")) {
				wait.until(ExpectedConditions.elementToBeClickable(element));
			} else if (waitCondition.equalsIgnoreCase("selected")) {
				wait.until(ExpectedConditions.elementToBeSelected(element));
			} else if (waitCondition.equalsIgnoreCase("invisible")) {
				wait.until(ExpectedConditions.invisibilityOf(element));
			} else {
				// Default to visibility
				wait.until(ExpectedConditions.visibilityOf(element));
			}

			logger.info("Wait successful for condition: " + waitCondition);
		} catch (Exception e) {
			logger.severe("Error during wait: " + e.getMessage());
			Assert.fail("Wait failed for condition: " + waitCondition);
		}
	}

	/**
	 * Wait for element visibility (convenience method)
	 */
	protected static void waitForElementVisibility(WebElement element, int seconds) {
		waitForElement(element, seconds, "visible");
	}

	/**
	 * Wait for element to be clickable (convenience method)
	 */
	protected static void waitForElementToBeClickable(WebElement element, int seconds) {
		waitForElement(element, seconds, "clickable");
	}

	/**
	 * Implicit wait
	 */
	protected static void implicitWait(int seconds) {
		try {
			getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
			logger.info("Implicit wait set to: " + seconds + " seconds");
		} catch (Exception e) {
			logger.severe("Error setting implicit wait: " + e.getMessage());
			Assert.fail("Error: Failed to set implicit wait");
		}
	}

	/**
	 * Hard wait (Thread.sleep)
	 */
	protected static void hardWait(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
			logger.info("Hard wait completed: " + seconds + " seconds");
		} catch (InterruptedException e) {
			logger.warning("Hard wait interrupted: " + e.getMessage());
			Thread.currentThread().interrupt();
		}
	}

	/**
	 * Take screenshot with auto directory creation
	 */
	protected static void takeScreenShots() {
		try {
			// Create directory if it doesn't exist
			File screenshotDir = new File(SCREENSHOT_DIR);
			if (!screenshotDir.exists()) {
				screenshotDir.mkdirs();
				logger.info("Screenshot directory created: " + SCREENSHOT_DIR);
			}

			Date currentDate = new Date();
			String fileName = currentDate.toString().replace(" ", "_").replace(":", "_");

			File source = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
			File destination = new File(SCREENSHOT_DIR + fileName + ".png");

			FileHandler.copy(source, destination);
			logger.info("Screenshot saved: " + destination.getAbsolutePath());

		} catch (Exception e) {
			logger.severe("Error taking screenshot: " + e.getMessage());
			Assert.fail("Error: Failed to take screenshot");
		}
	}

	/**
	 * Handle simple alerts
	 */
	protected static void handleAlert(String action) {
		try {
			WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(EXPLICIT_WAIT));
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());

			if (action.equalsIgnoreCase("accept")) {
				alert.accept();
				logger.info("Alert accepted");
			} else if (action.equalsIgnoreCase("dismiss")) {
				alert.dismiss();
				logger.info("Alert dismissed");
			} else if (action.equalsIgnoreCase("getText")) {
				String alertText = alert.getText();
				logger.info("Alert text: " + alertText);
				alert.accept();
			}
		} catch (Exception e) {
			logger.severe("Error handling alert: " + e.getMessage());
			Assert.fail("Error: Failed to handle alert");
		}
	}

	/**
	 * Navigate using browser buttons
	 */
	protected static void navigate(String action) {
		try {
			if (action.equalsIgnoreCase("back")) {
				getDriver().navigate().back();
				logger.info("Navigated back");
			} else if (action.equalsIgnoreCase("forward")) {
				getDriver().navigate().forward();
				logger.info("Navigated forward");
			} else if (action.equalsIgnoreCase("refresh")) {
				getDriver().navigate().refresh();
				logger.info("Page refreshed");
			}
		} catch (Exception e) {
			logger.severe("Error during navigation: " + e.getMessage());
			Assert.fail("Error: Failed to navigate");
		}
	}

	/**
	 * Action class methods (mouse hover, right-click, double-click)
	 */
	protected static void performAction(WebElement element, String action) {
		try {
			Actions actions = new Actions(getDriver());

			if (action.equalsIgnoreCase("hover")) {
				actions.moveToElement(element).perform();
				logger.info("Hovered over element");
			} else if (action.equalsIgnoreCase("right_click")) {
				actions.contextClick(element).perform();
				logger.info("Right-clicked element");
			} else if (action.equalsIgnoreCase("double_click")) {
				actions.doubleClick(element).perform();
				logger.info("Double-clicked element");
			} else if (action.equalsIgnoreCase("click")) {
				actions.click(element).perform();
				logger.info("Clicked element via Actions");
			}
		} catch (Exception e) {
			logger.severe("Error performing action: " + e.getMessage());
			Assert.fail("Error: Failed to perform action");
		}
	}

	/**
	 * Dropdown: Select by visible text
	 */
	protected static void selectByVisibleText(WebElement element, String text) {
		try {
			waitForElementToBeClickable(element, EXPLICIT_WAIT);
			Select select = new Select(element);
			select.selectByVisibleText(text);
			logger.info("Selected by visible text: " + text);
		} catch (Exception e) {
			logger.severe("Error selecting by visible text: " + e.getMessage());
			Assert.fail("Error: Failed to select by visible text");
		}
	}

	/**
	 * Dropdown: Select by value
	 */
	protected static void selectByValue(WebElement element, String value) {
		try {
			waitForElementToBeClickable(element, EXPLICIT_WAIT);
			Select select = new Select(element);
			select.selectByValue(value);
			logger.info("Selected by value: " + value);
		} catch (Exception e) {
			logger.severe("Error selecting by value: " + e.getMessage());
			Assert.fail("Error: Failed to select by value");
		}
	}

	/**
	 * Dropdown: Get all options
	 */
	protected static List<WebElement> getDropdownOptions(WebElement element) {
		try {
			Select select = new Select(element);
			List<WebElement> options = select.getOptions();
			logger.info("Retrieved dropdown options. Count: " + options.size());
			return options;
		} catch (Exception e) {
			logger.severe("Error getting dropdown options: " + e.getMessage());
			Assert.fail("Error: Failed to get dropdown options");
			return null;
		}
	}

	/**
	 * JavaScript execution
	 */
	protected static void executeJavaScript(String script, WebElement element) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) getDriver();
			js.executeScript(script, element);
			logger.info("JavaScript executed successfully");
		} catch (Exception e) {
			logger.severe("Error executing JavaScript: " + e.getMessage());
			Assert.fail("Error: Failed to execute JavaScript");
		}
	}

	/**
	 * JavaScript scroll to element
	 */
	protected static void scrollToElement(WebElement element) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) getDriver();
			js.executeScript("arguments[0].scrollIntoView(true);", element);
			logger.info("Scrolled to element");
		} catch (Exception e) {
			logger.severe("Error scrolling to element: " + e.getMessage());
			Assert.fail("Error: Failed to scroll to element");
		}
	}

	/**
	 * Verify page title assertion
	 */
	protected static void verifyPageTitle(String expectedTitle) {
		try {
			String actualTitle = getDriver().getTitle();
			Assert.assertEquals(actualTitle, expectedTitle, "Page title mismatch");
			logger.info("Page title verified: " + actualTitle);
		} catch (AssertionError e) {
			logger.severe("Title assertion failed: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Verify element text assertion
	 */
	protected static void verifyElementText(WebElement element, String expectedText) {
		try {
			String actualText = getElementText(element);
			Assert.assertEquals(actualText, expectedText, "Element text mismatch");
			logger.info("Element text verified: " + actualText);
		} catch (AssertionError e) {
			logger.severe("Text assertion failed: " + e.getMessage());
			throw e;
		}
	}
}
