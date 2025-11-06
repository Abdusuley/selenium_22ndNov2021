package module5;

import org.testng.annotations.Test;

public class Grouping {

	@Test(groups = "HomePage", priority = 0)
	public void TC1() {
		System.out.println("HomePageTest1");
	}

	@Test(groups = "ContactUs", priority = 10)
	public void TC2() {
		System.out.println("ContactUs1");
	}

	@Test(groups = "ContactUs", priority = 12)
	public void TC3() {
		System.out.println("ContactUs2");
	}

	@Test(groups = "HomePage", priority = 1)
	public void TC4() {
		System.out.println("HomePageTest2");
	}

	@Test(groups = "Services", priority = 25)
	public void TC5() {
		System.out.println("Services1");
	}

	@Test(groups = "ContactUs", priority = 15)
	public void TC6() {
		System.out.println("ContactUs3");
	}

	@Test(groups = "HomePage", priority = 2)
	public void TC7() {
		System.out.println("HomePageTest3");
	}

	@Test(groups = "Services", priority = 26)
	public void TC8() {
		System.out.println("Services2");
	}

	@Test(groups = "HomePage", priority = 3, enabled = false)
	public void TC9() {
		System.out.println("HomePageTest4");
	}

}
