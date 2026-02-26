package asserts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class Assert_1 {
WebDriver driver;
@Test
public void hardassert() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.get("https://google.com");
	String expected="google";
	String Actual=driver.getTitle();
	Assert.assertEquals(Actual, expected);
	driver.findElement(By.partialLinkText("Gmail")).click();
	String text=driver.getTitle();
	System.out.println(text);
}


}


