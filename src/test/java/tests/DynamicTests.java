package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import io.restassured.response.Response;

public class DynamicTests extends BaseTest {

	public static List<Object[]> fetchTestData() {
		return utils.ExcelUtils.readExcel("API_Test_Cases.xls");
	}

	@ParameterizedTest
	@MethodSource("fetchTestData")
	public void runDynamicTests(String testCaseId, String operation, String endpoint, String inputData,
			int expectedStatusCode) {
		Response response = null;

		switch (operation) {
		case "GET":
			response = utils.ApiUtils.get(endpoint);
			break;
		case "POST":
			response = utils.ApiUtils.post(endpoint, inputData);
			break;
		case "PUT":
			response = utils.ApiUtils.put(endpoint, inputData);
			break;
		case "DELETE":
			response = utils.ApiUtils.delete(endpoint);
			break;
		default:
			throw new IllegalArgumentException("Unsupported operation: " + operation);
		}

		assertEquals(expectedStatusCode, response.getStatusCode(),
				"Test Case ID: " + testCaseId + " - Expected status code doesn't match for " + operation);
	}
}
