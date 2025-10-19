package simpleRestApi;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC_03_Put_Request {

	@Test
	public void put_request_submit() {

		RestAssured.baseURI = "https://gorest.co.in/public/v2/users";

		RequestSpecification httprequest = RestAssured.given();

		JSONObject inputparam = new JSONObject();

		inputparam.put("name", "blackcobrakai");
		inputparam.put("email", "blackcobrakai@api.com");
		inputparam.put("gender", "female");
		inputparam.put("status", "inactive");

		String token = "ad526be0078fec8c8b27a77bf8670122f050eec6e2cdf29c103de35db0c9ed69";

		httprequest.body(inputparam.toString());
		httprequest.header("Content-Type", "application/json");
		httprequest.header("Authorization", "Bearer " + token);

		Response resp_output = httprequest.request(Method.PUT, "/6947040"); // 6947040
		String response = resp_output.getBody().asString();
		System.out.println("The output body is:" + response);

		int statuscode = resp_output.getStatusCode();
		System.out.println("The output statu code is:" + statuscode);
		Assert.assertEquals(statuscode, 200);

		String statusLine = resp_output.getStatusLine();
		System.out.println("The output status line is:" + statusLine);
		Assert.assertEquals(statusLine, "HTTP/1.1 200 OK");

		String name = resp_output.jsonPath().getString("name");
		System.out.println("The value of output name is:" + name);
		Assert.assertEquals(name, "blackcobrakai");
		if (name.equalsIgnoreCase("blackcobrakai")) {
			System.out.println("Value is Matched");
		} else {
			System.out.println("Value is Not Mismatched");
		}

		String email = resp_output.jsonPath().getString("email");
		System.out.println("The Value of output email is:" + email);
		Assert.assertEquals(email, "blackcobrakai@api.com");

		String gender = resp_output.jsonPath().getString("gender");
		System.out.println("The Value of output gender is:" + gender);
		Assert.assertEquals(gender, "female");

		String status = resp_output.jsonPath().getString("status");
		System.out.println("The Value of status is:" + status);
		Assert.assertEquals(status, "inactive");

		String content_type = resp_output.headers().get("Content-Type").toString();
		System.out.println("The content Type is:" + content_type);

		String connection = resp_output.headers().get("Connection").toString();
		System.out.println("The connection is:" + connection);

	}

}
