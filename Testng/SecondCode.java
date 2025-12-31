package Testng;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class SecondCode {

	
		ChromeDriver driver=new ChromeDriver();
		@Test
	void run()
	{
		driver.get("https://www.youtube.com"); // To open the youtube webpage
		driver.manage().window().maximize(); //To Maximize the window
	
	}

}
