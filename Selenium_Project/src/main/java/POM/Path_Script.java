package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Path_Script {

	@FindBy(xpath = "//input[@class='gsc-input']")
	private WebElement search;

	@FindBy(id = "radio1")
	private WebElement gender;

	public Path_Script(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void searchfield(String searchdata) {
		search.sendKeys(searchdata);
	}

	public void selectgender() {
		gender.click();

	}
}
