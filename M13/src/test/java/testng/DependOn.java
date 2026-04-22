package testng;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependOn {
	@Test
	public void createAccount() {
		Reporter.log("account is created", true);
	}

	@Test(dependsOnMethods = "createAccount")
	public void updateAccount() {
		Reporter.log("account is updated", true);
	}

	@Test()
	public void deleteAccount() {
		Reporter.log("account is deleted", true);
	}
}
