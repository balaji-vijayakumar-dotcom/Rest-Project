package datadriventest;

import java.io.IOException;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC04_Delete_DataDriven {

	@Test(dataProvider = "deletedata")
	public void delete_datadriven(String id, String statuscode, String statusline) {

		RestAssured.baseURI = "https://gorest.co.in/public/v2/users";

		RequestSpecification httprequest = RestAssured.given();

		String token = "ad526be0078fec8c8b27a77bf8670122f050eec6e2cdf29c103de35db0c9ed69";

		httprequest.header("Content-Type", "application/json");
		httprequest.header("Authorization", "Bearer " + token);

		Response resp_output = httprequest.request(Method.DELETE, "/" + id); // , , ,
		String response = resp_output.getBody().asString();
		System.out.println("The output body is:" + response);

		int statusCode = resp_output.getStatusCode();
		String code = String.valueOf(statusCode);
		System.out.println("The output statu code is:" + code);
		Assert.assertEquals(code, statuscode);

		String statusLine = resp_output.getStatusLine();
		System.out.println("The output status line is:" + statusLine);
		Assert.assertEquals(statusLine, statusline);

	}

	@DataProvider(name = "deletedata")
	public Object[][] getdata() throws IOException {
		return Data_Library.readdataexcel();
	}

}
