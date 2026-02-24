package dataProvider;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.DataProvider;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class TestDataProvider {

	@DataProvider
	public static Object[][] sendData() {
		return new Object[][] { { "lamdulyandubhai@kokamada.com", "Lamdulyandubhai@1", "iphone 13 pro" },
				{ "lamdulyandubhai@kokamada.com", "Lamdulyandubhai@1", "Zara Coat 3" },
				{ "lamdulyandubhai@kokamada.com", "Lamdulyandubhai@1", "Adidas Original" } };
	}

	@DataProvider
	public static Object[][] sendHashData() {
		HashMap<String, String> hashData1 = new HashMap<String, String>();
		hashData1.put("eMail", "lamdulyandubhai@kokamada.com");
		hashData1.put("Pwd", "Lamdulyandubhai@1");
		hashData1.put("productCheckList", "iphone 13 pro");

		HashMap<String, String> hashData2 = new HashMap<String, String>();
		hashData2.put("eMail", "lamdulyandubhai@kokamada.com");
		hashData2.put("Pwd", "Lamdulyandubhai@1");
		hashData2.put("productCheckList", "Zara Coat 3");

		HashMap<String, String> hashData3 = new HashMap<String, String>();
		hashData3.put("eMail", "lamdulyandubhai@kokamada.com");
		hashData3.put("Pwd", "Lamdulyandubhai@1");
		hashData3.put("productCheckList", "Adidas Original");

		return new Object[][] { { hashData1 }, { hashData2 }, { hashData3 } };
	}

	@DataProvider
	public static Iterator<Object[]> sendJsonData() throws IOException {

		// Convert JSON to String
		File jsonFile = new File(System.getProperty("user.dir") + "\\Data.json");
		String jsonContent = FileUtils.readFileToString(jsonFile, StandardCharsets.UTF_8);

		// Convert String to HashMap
		ObjectMapper mapStringToHashMap = new ObjectMapper();
		List<HashMap<String, String>> jsonData = mapStringToHashMap.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		// return new Object[][] { { jsonData.get(0) }, { jsonData.get(1) }, { jsonData.get(2) } };
		// return jsonData.stream().map(a -> new Object[]{a}).toArray(Object[][]::new);
		return jsonData.stream().map(a -> new Object[] { a }).iterator();
	}
}