package stepdefinations;

import java.util.List;

//import junit.framework.Assert;
import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import resources.APIResources;
import resources.APIUtils;
import pojo.ListBooks;
import pojo.ListOfBookResponse;
import resources.TestDataProvider; //post order api body

public class StepDefinationAll {

	Response res;
	JsonPath js;
	RequestSpecification rs;
	String order_Id;

	@Given("add request payload") // book status api
	public void add_request_payload() {
		rs = APIUtils.getRequest();
	}

	@When("send {string} request with http request")   //error 
	public void send_request_with_http_request(String resources) {
		APIResources apires = APIResources.valueOf(resources);

		if (apires.getResources().equalsIgnoreCase("getBookStatus")) {
			res = rs.when().get(apires.getResources()); // here only store all response into Response object
		} else if (apires.getResources().equalsIgnoreCase("getListOfbooks")) {
			res = rs.when().get(apires.getResources());
		} else if (apires.getResources().equalsIgnoreCase("getSingleBook")) {
			res = rs.when().get(apires.getResources());
		} else if (apires.getResources().equalsIgnoreCase("postSubmitanOrder")) {
			res = rs.when().get(apires.getResources());
		} else if (apires.getResources().equalsIgnoreCase("deleteanOrder")) {
			res = rs.when().get(apires.getResources());
		}

	}

	@Then("the response is displayed with statuscode {string}")
	public void the_response_is_display_with_statuscode(String statusCodeStr) {

		int expectedStatusCode = Integer.parseInt(statusCodeStr);
		res.then().assertThat().statusCode(expectedStatusCode);

	}

	@Then("response contains status is {string}")
	public void response_is_contain_status_is(String reqvalue) {
		String Bodyreq = res.getBody().asString(); // get req body from response object and convertinto string
		js = new JsonPath(Bodyreq); // covert string body into JSON
		Assert.assertEquals(js.getString("status"), reqvalue);
	}

	// list of books api
	@Given("add request api payload with input query parameters {string} and {string}")
	public void add_request_api_payload_with_input_query_parameters_and(String type, String limit) {
		rs = APIUtils.getRequest().queryParam("type", type).queryParam("limit",limit);
	}

	@Then("validate the count of response list of books")
	public void validate_the_count_of_response_list_of_books() {

		ListOfBookResponse list = new ListOfBookResponse(); // serialization java object create
		list = res.as(ListOfBookResponse.class); // response or json response store in class object
		List<ListBooks> books = list.getMylist();
		int count1 = books.size();     //find the size fo array
		System.out.println("getbook list api responce totkel books data :" +  count1);

	}

//singe book details api
	
	@Given("add request payload for single book api with query param {string}")
	public void add_request_payload_for_single_book_api_with_query_param(String id) {
		rs = APIUtils.getRequest().pathParam("id",id);
	}

	// submit book api
	@Given("add request payload with request body for post request")
	public void add_request_payload_with_request_body_for_post_request() {
		rs = APIUtils.postRequest().body(TestDataProvider.submitOrderApiBody(1, "API Automation"));
		
	}

	@Then("the response contains created and orderId")
	public void the_response_contains_created_and_created() {
		String Bodyreq2 = res.getBody().asString(); // get req body from response object and convertinto string
		js = new JsonPath(Bodyreq2); // covert string body into JSON
		order_Id = js.getString("orderId");
		Assert.assertEquals(js.getString("created"), "true");
		Assert.assertEquals(js.getString("orderId"), order_Id);
		
	}

//delete order api 
	@Given("add request payload with pass orderId")
	public void add_request_payload_with_pass_order_id() {
		rs = APIUtils.getRequest().pathParam("orderId", order_Id);
		
	}

	@Then("the response is displayed with statuscode is {string}")
	public void the_response_is_displayed_with_statuscode(String code) {
		System.out.println("delete api request reosonse code is :" + res.getStatusCode());
		Assert.assertEquals(res.getStatusCode(), code);
		
	}

}
