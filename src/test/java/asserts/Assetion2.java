package asserts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assetion2 {
WebDriver driver;
@Test 
public  void example() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.get("https://www.google.com");
	String expected="google";
	String Actual=driver.getTitle();
	Assert.assertFalse(true);
}

}
