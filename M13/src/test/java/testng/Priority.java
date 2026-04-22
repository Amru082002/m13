package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
   @Test(priority = 0,enabled = false)
	public void createContact() {
		Reporter.log("contact is created", true);
	}
    @Test(priority =1 )
	public void updateContact() {
		Reporter.log("contact is updated", true);
	}
@Test(priority = 2)
	public void deleteContact() {
		Reporter.log("contact is deleted", true);
	}
}
