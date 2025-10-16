package Generic_Class;

import java.awt.AWTException;
import java.awt.Robot;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Concrete_Classes {
	public WebDriver driver;

	@Test
	public void actionclasses() throws AWTException {
		Select sc = new Select(null);
		Actions ac = new Actions(driver);
		Robot r = new Robot();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		TakesScreenshot ts = (TakesScreenshot) driver;
	}
}
