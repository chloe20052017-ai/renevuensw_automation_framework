package steps;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static org.junit.Assert.*;

public class OpenLibraryAuthorSteps {

    private static final String AUTHOR_ENDPOINT = "https://openlibrary.org/authors/OL1A.json";
    private Response response;

    @Given("the OpenLibrary author endpoint is available")
    public void the_openlibrary_author_endpoint_is_available() {
        // Optional: base URI not required since we're using full URL, but kept simple for demo clarity.
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @When("I send a GET request to the author endpoint")
    public void i_send_a_get_request_to_the_author_endpoint() {
        response = RestAssured
                .given()
                .accept(ContentType.JSON)
                .when()
                .get(AUTHOR_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        assertNotNull("Response should not be null", response);
        assertEquals(expectedStatusCode.intValue(), response.statusCode());
    }

    @Then("the response content type should be JSON")
    public void the_response_content_type_should_be_json() {
        // RestAssured may include charset in header (e.g. application/json; charset=utf-8),
        // so we assert it starts with application/json.
        String contentType = response.getHeader("Content-Type");
        assertNotNull("Content-Type header should exist", contentType);
        assertTrue("Expected JSON Content-Type but was: " + contentType,
                contentType.toLowerCase().startsWith("application/json"));
    }

    @Then("the {string} field should be {string}")
    public void the_field_should_be(String fieldName, String expectedValue) {
        // Example: "personal_name"
        String actualValue = response.jsonPath().getString(fieldName);
        assertEquals("Mismatch for field: " + fieldName, expectedValue, actualValue);
    }

    @Then("the {string} list should contain {string}")
    public void the_list_should_contain(String listFieldName, String expectedItem) {
        // Example: "alternate_names"
        assertNotNull("List field is missing: " + listFieldName, response.jsonPath().getList(listFieldName));
        assertTrue(
                "Expected list '" + listFieldName + "' to contain '" + expectedItem + "' but it did not.",
                response.jsonPath().getList(listFieldName).contains(expectedItem)
        );
    }
}
