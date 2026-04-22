package hardcoding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class sample {

	public static void main(String[] args) {
	Date d=new Date();
	System.out.println(d);//Sun Mar 22 08:20:34 IST 2026
	SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
	String currentdate = sim.format(d);
	System.out.println(currentdate);//22-03-2026
	Calendar cal = sim.getCalendar();
	cal.add(cal.DAY_OF_MONTH, 30);
	String expdate = sim.format(cal.getTime());
	System.out.println(expdate);//21-04-2026
	

	}

}
