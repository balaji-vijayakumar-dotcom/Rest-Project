package simpleRestApi;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC_05_Delete_Request {

	@Test
	public void delete_Request_submit() {

		RestAssured.baseURI = "https://gorest.co.in/public/v2/users";

		RequestSpecification httprequest = RestAssured.given();
		String token = "ad526be0078fec8c8b27a77bf8670122f050eec6e2cdf29c103de35db0c9ed69";

		httprequest.header("Content-Type", "application/json");
		httprequest.header("Authorization", "Bearer " + token);

		Response resp_output = httprequest.request(Method.DELETE, "/6947040"); // 6947040
		String response = resp_output.getBody().asString();
		System.out.println("The output body is:" + response);

		int statuscode = resp_output.getStatusCode();
		System.out.println("The output statu code is:" + statuscode);
		Assert.assertEquals(statuscode, 204);

		String statusLine = resp_output.getStatusLine();
		System.out.println("The output status line is:" + statusLine);
		Assert.assertEquals(statusLine, "HTTP/1.1 204 No Content");

	}

}
