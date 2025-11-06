package module5;

import org.testng.annotations.Test;

public class priority {

	@Test(priority = 0)
	public void Pune() {
		System.out.println("This is the Test Case 1");
	}

	@Test(priority = 2)
	public void Banglore() {
		System.out.println("This is the Test Case 2");
	}

	@Test(priority = 1)
	public void Mumbai() {
		System.out.println("This is the Test Case 3");
	}

	@Test(priority = 5)
	public void Hyderabad() {
		System.out.println("This is the Test Case 4");
	}
	
	@Test(priority = 99)
	public void Chennai() {
		System.out.println("This is the Test Case 5");
	}	
	
}
