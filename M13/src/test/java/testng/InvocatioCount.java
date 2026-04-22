package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocatioCount {
   @Test(invocationCount = 4)
	public void sample() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/");
	     driver.findElement(By.id("small-searchterms"))
	     .sendKeys("sunglasses");//mobile//iphone//laptop
	     Thread.sleep(2000);
	     driver.quit();
		
	}
}
