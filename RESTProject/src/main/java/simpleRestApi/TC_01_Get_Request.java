package simpleRestApi;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC_01_Get_Request {

	@Test
	public void Get_Request_flaw() {

		RestAssured.baseURI = "https://gorest.co.in/public/v2/users";

		RequestSpecification httprequest = RestAssured.given();

		String token = "ad526be0078fec8c8b27a77bf8670122f050eec6e2cdf29c103de35db0c9ed69";

		httprequest.header("Content-Type", "application/json");
		httprequest.header("Authorization", "Bearer " + token);

		Response resp_payload = httprequest.request(Method.GET, "/6947040"); // 6947040
		String response = resp_payload.getBody().asString();
		System.out.println("The response body is:" + response);

		int st_code = resp_payload.getStatusCode();
		System.out.println("The status code is:" + st_code);
		Assert.assertEquals(st_code, 200);

		String st_line = resp_payload.getStatusLine();
		System.out.println("The status line is:" + st_line);
		Assert.assertEquals(st_line, "HTTP/1.1 200 OK");

		String name = resp_payload.jsonPath().getString("name");
		System.out.println("The value of name is:" + name);
		Assert.assertEquals(name, "blackcobrakai");
		if (name.equalsIgnoreCase("blackcobrakai")) {
			System.out.println("Value is Matched");
		} else {
			System.out.println("Value is Not Mismatched");
		}

		String email = resp_payload.jsonPath().getString("email");
		System.out.println("The Value of email is:" + email);
		Assert.assertEquals(email, "blackcobrakai@api.com");

		String gender = resp_payload.jsonPath().getString("gender");
		System.out.println("The Value of gender is:" + gender);
		Assert.assertEquals(gender, "male");

		String status = resp_payload.jsonPath().getString("status");
		System.out.println("The Value of status is:" + status);
		Assert.assertEquals(status, "active");

		String content_type = resp_payload.headers().get("Content-Type").toString();
		System.out.println("The content Type is:" + content_type);

		String connection = resp_payload.headers().get("Connection").toString();
		System.out.println("The connection is:" + connection);

	}

}
