package oct8;


import org.testng.annotations.Test;
import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import config.AppUtil1;

public class SecondTestNG extends AppUtil1{
	@Test(priority = 1)
	public void addition() {
		driver.findElement(By.xpath("//tbody/tr[1]/td[1]/input[1]")).sendKeys("245");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		driver.findElement(By.xpath("//tbody/tr[2]/td[5]/input[1]")).click();
		driver.findElement(By.xpath("//tbody/tr[1]/td[1]/input[1]")).sendKeys("456");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		driver.findElement(By.xpath("//tbody/tr[5]/td[4]/input[1]")).click();
		String addres=driver.findElement(By.xpath("//tbody/tr[1]/td[1]/input[1]")).getAttribute("value");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Reporter.log(addres+"runner in addition meethod",true);
	}
	@Test(priority = 0)
	public void multiplication() {
		driver.findElement(By.xpath("//tbody/tr[1]/td[1]/input[1]")).sendKeys("34");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		driver.findElement(By.xpath("//tbody/tr[4]/td[5]/input[1]")).click();
		driver.findElement(By.xpath("//tbody/tr[1]/td[1]/input[1]")).sendKeys("56");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.findElement(By.xpath("//tbody/tr[5]/td[4]/input[1]")).click();
		String multres=driver.findElement(By.xpath("//tbody/tr[1]/td[1]/input[1]")).getAttribute("value");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		Reporter.log(multres+"runner in multiplcation",true);
		
	}

}