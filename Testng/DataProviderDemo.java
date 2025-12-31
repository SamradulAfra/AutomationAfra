package Testng;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {

		 
	    // The Test method that consumes the data
	    	@Test(dataProvider = "loginData")
	    	public void testLogin(String username, String password) {
	        System.out.println("login with Username: " + username);
	        System.out.println(" login with Password: " + password);
	        
	       
	    }
	    // The DataProvider method
	    @DataProvider(name = "loginData")
	    public String[][] provideLoginData() throws IOException
	    {
	    
	                 String[][] data= DataProviderDynamic.getExcelData();
	        	
	                 return data;
	        }	

}
