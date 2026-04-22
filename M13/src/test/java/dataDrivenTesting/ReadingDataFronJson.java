package dataDrivenTesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadingDataFronJson {

	public static void main(String[] args) throws IOException, ParseException {
		FileReader reader=new FileReader("./src\\test\\resources\\CommonData.json");
		JSONParser ref=new JSONParser();
		Object javaobj = ref.parse(reader);
		JSONObject jsonobj=(JSONObject)javaobj;
		String value = jsonobj.get("browser").toString();
		System.out.println(value);

	}

}
