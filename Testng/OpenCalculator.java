package Testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OpenCalculator {
	@Test
	void OpenCalculato() {
		ChromeDriver Calc=new ChromeDriver();
		Calc.get("https://www.calculator.net/");
		Calc.manage().window().maximize();
		
		
		
	}
	

}
