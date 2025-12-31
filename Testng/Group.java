package Testng;

import org.testng.annotations.Test;

public class Group {
	
	@Test(groups = {"Fruit"})
	public void Grape()
	{
		System.out.println("Grape");
	}
	@Test(groups = {"Vegetable"})
	public void Carrot()
	{
		System.out.println("Carrot");
	}
	@Test(groups = {"Fruit"})
	public void Apple()
	{
		System.out.println("Apple");
	}
	@Test(groups = {"Fruit"})
	public void Pome()
	{
		System.out.println("Pomegranet");
	}
	@Test(groups = {"Spices"})
	public void Pepper()
	{
		System.out.println("Pepper");
	}
	@Test(groups = {"Spices"})
	public void Clove()
	{
	System.out.println("Clove");
	}
	@Test(groups = {"Fruit"})
	public void Banana()
	{
		System.out.println("Banana");
	}
	@Test(groups = {"Vegetable"})
	public void Beet()
	{
		System.out.println("BeetRoot" );
	}
		
	}


