package Testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OpenElysium {
	@Test
	void OpenElysiu() {
		ChromeDriver Ely=new ChromeDriver();
		Ely.get("https://elysiumtechnologies.com/");
		Ely.manage().window().maximize();
		
		
		
	}

}
