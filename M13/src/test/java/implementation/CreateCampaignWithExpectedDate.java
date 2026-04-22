package implementation;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import genericUtility.ExcelUtilities;
import genericUtility.JavaUtilities;
import genericUtility.PropertyUtilities;
import genericUtility.SeleniumUtilities;
import pom.CreateCampaignPage;
import pom.Homepage;
import pom.LoginPage;

public class CreateCampaignWithExpectedDate {

	public static void main(String[] args) throws IOException {
		
		PropertyUtilities plib=new PropertyUtilities();
		ExcelUtilities elib=new ExcelUtilities();
		JavaUtilities jlib=new JavaUtilities();
		SeleniumUtilities slib=new SeleniumUtilities();
		String BROWSER = plib.toReadDataFromProperties("browser");
		String URL = plib.toReadDataFromProperties("url");
		String USERNAME = plib.toReadDataFromProperties("username");
		String PASSWORD = plib.toReadDataFromProperties("password");
		
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign", 1, 1);
		
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			ChromeOptions settings = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>();
		    prefs.put("profile.password_manager_leak_detection", false);
		    settings.setExperimentalOption("prefs", prefs);
			driver=new ChromeDriver(settings);
		}
		else if(BROWSER.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		
		slib.maximize(driver);
		slib.implicitWait(driver);
		driver.get(URL);
		//loginPage
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(USERNAME);
		lp.getPassword().sendKeys(PASSWORD);
		lp.getLoginButton().click();
		
		//homepage
		Homepage hp=new Homepage(driver);
		hp.getCreatecampaign().click();
		
		//CreateCampaignPage
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignname().sendKeys(CAMPAIGNNAME+jlib.randomalphabet());
		WebElement targetsize =ccp.getTargetsize();
		targetsize.clear();
		targetsize.sendKeys(TARGETSIZE);
		ccp.getExpectedclosedate().sendKeys(jlib.expectedDate());
		ccp.getCreatecampaignbutton().click();
		
		WebElement toastmsg = hp.getToastmsg();
	    slib.explicitWait(driver, toastmsg);
		String msg = toastmsg.getText();
		if(msg.contains(CAMPAIGNNAME)) {
			System.out.println("campaign is created");
		}
		else {
			System.out.println("campaign is not created");
		}
		WebElement profile = hp.getUsericon();
		slib.clickOnElement(driver, profile);
		hp.getLogout().click();
		driver.quit();
	}

}
