package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample {
     @Test
	public void zepto() {
		Reporter.log("hello zepto users", true);
	}
    @Test
	public void blinkit() {
		Reporter.log("hello blinkit users", true);
	}
    @Test
	public void instamart() {
		Reporter.log("hello instamart users", true);
	}
    @Test
	public void jiomart() {
		Reporter.log("hello jiomart users", true);
	}
}
