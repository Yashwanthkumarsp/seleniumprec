package TestScript;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Generic_Class.BrowerHandle;
import POM.Path_Script;

public class Script1_Test extends BrowerHandle {
	@Test
	public void action1() throws IOException, InterruptedException {
		Path_Script path = new Path_Script(driver);
		path.searchfield("Hello,How are you");
		path.selectgender();
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='iframe1']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",frame1);
		driver.switchTo().frame(0);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", (driver.findElement(By.id("u_0_1_tL"))));
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dst = new File("C:\\Users\\HP\\Downloads\\createfile\\framescreenshot.png");
		FileUtils.copyFile(src, dst);
	}
}