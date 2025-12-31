package Testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class StaticParameter {
	WebDriver driver= new ChromeDriver();
	
	@Test
    @Parameters({"browser", "url"})
    public void testLogin(String browser, String url) {
       System.out.println("Using " + browser + " on " + url);
        driver.get(url);
        
    }
	


}
