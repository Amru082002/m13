package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtilities {

	public String randomalphabet() {
		Random r = new Random();
		char upper = (char) ('A' + r.nextInt(26));
		String alpha = "" + upper;
		return alpha;
	}

	public int randomNumber() {
		Random r = new Random();
		int randomnum = r.nextInt(1000);
		return randomnum;
	}

	public String currentDate() {
		Date d = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String currentdate = sim.format(d);
		return currentdate;
	}

	public String expectedDate() {
		Date d = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String currentdate = sim.format(d);
		Calendar cal = sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 30);
		String expdate = sim.format(cal.getTime());
		return expdate;
	}
}
