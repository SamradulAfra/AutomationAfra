package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTestNGCode {
	
@Test	
void First()
{
		
		WebDriver s=new ChromeDriver();
		s.get("https://www.selenium.dev/selenium/web/web-form.html");
		//s.findElement(By.id("my-text-id")).sendKeys("Afra");
		//s.findElement(By.name("my-password")).sendKeys("Afra@123");
		s.findElement(By.name("my-textarea")).sendKeys("Test Text Area");
		s.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[4]/input")).sendKeys("Test Disable");
		s.findElement(By.xpath("/html/body/main/div/form/div/div[1]/div/a")).click();
		s.findElement(By.xpath("/html/body/ul/li[1]/a")).click();
		s.findElement(By.xpath("/html/body/div/a/strong")).click();
		s.findElement(By.name("windowOne")).click();
		
}

}

