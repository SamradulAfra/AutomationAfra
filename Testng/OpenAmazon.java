package Testng;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class OpenAmazon {

	ChromeDriver Amazon=new ChromeDriver();
	
	@Test
	void OpenAmazo() {
		Amazon.get("https://www.amazon.in/");
		Amazon.manage().window().maximize();
		
		
	}

}
