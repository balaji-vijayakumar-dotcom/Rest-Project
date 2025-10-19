package simpleRestApi;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC_02_Post_Request {

	@Test
	public void post_request_submit() {

		RestAssured.baseURI = "https://gorest.co.in/public/v2/users";

		RequestSpecification httprequest = RestAssured.given();

		JSONObject inputparam = new JSONObject();

		inputparam.put("name", "cobrakai");
		inputparam.put("email", "cobrakai@api.com");
		inputparam.put("gender", "male");
		inputparam.put("status", "active");

		String token = "ad526be0078fec8c8b27a77bf8670122f050eec6e2cdf29c103de35db0c9ed69";

		httprequest.body(inputparam.toString());
		httprequest.header("Content-Type", "application/json");
		httprequest.header("Authorization", "Bearer " + token);

		Response resp_output = httprequest.request(Method.POST); // 6946752
		String response = resp_output.getBody().asString();
		System.out.println("The output body is:" + response);

		int statuscode = resp_output.getStatusCode();
		System.out.println("The output statu code is:" + statuscode);
		Assert.assertEquals(statuscode, 201);

		String statusLine = resp_output.getStatusLine();
		System.out.println("The output status line is:" + statusLine);
		Assert.assertEquals(statusLine, "HTTP/1.1 201 Created");

	}

}
