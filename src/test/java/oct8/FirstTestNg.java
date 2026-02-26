package oct8;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import config.AppUtil;

public class FirstTestNg extends AppUtil{
	@Test
	public void admin() {
		driver.findElement(By.xpath("//b[normalize-space()='Admin']")).click();
		Reporter.log("admin page",true);
	}
	@Test
	public void pim() {
		driver.findElement(By.xpath("//b[normalize-space()='PIM']")).click();
		Reporter.log("pim page",true);
	}
	@Test
	public void leave() {
		driver.findElement(By.xpath("//b[normalize-space()='Leave']")).click();
		Reporter.log("leave page",true);
	}
 
}
