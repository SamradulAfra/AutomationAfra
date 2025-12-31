package Testng;

import org.testng.annotations.Test;

public class TestNGPriority {

	 
		@Test(priority=3)
		public void signOut()
		{
			System.out.println("Food came & started dinner");
		}
		@Test(priority = -2)
		public void signUp() {
			System.out.println("Getting ready for dinner");
		}
		
		@Test(priority = 0)
		public void login() {
			System.out.println("Start vehicle to reach hotel");
		}
		@Test(priority=2)
		public void addCart() {
			System.out.println("Order the food");
		}
		@Test(priority=1)
		public void SearchProduct() {
			System.out.println("Getting in to hotel");
			}
		@Test(priority=5)
		public void End()
		{
			System.out.println("Pay bill and Finished");		
	}

	 
	 
}
