package utils;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class GenericUtils {

	public WebDriver driver;

	public GenericUtils(WebDriver driver) {
		this.driver = driver;
	}

	public void SwitchWindowToChild() {
		Set<String> s = driver.getWindowHandles();
		Iterator<String> i = s.iterator();
		String parentWindowID = (String) i.next();
		String childWindowID = (String) i.next();
		driver.switchTo().window(childWindowID);
	}

}
