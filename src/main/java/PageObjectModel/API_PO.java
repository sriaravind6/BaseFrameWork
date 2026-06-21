package PageObjectModel;

import io.cucumber.core.internal.com.fasterxml.jackson.core.JsonProcessingException;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.poi.ss.formula.functions.T;

public class API_PO {
    public Response getRequestWithStatusCode(String baseUri,String pathUri,int statuscode){
        Response res = RestAssured.given()
                .baseUri(baseUri)
                .contentType("Application/json")
                .when()
                .get(pathUri)
                .then()
                .statusCode(statuscode)
                .extract().response();
        return res;
    }
    public Response postRequestWithStatusCode(T requesBody,String baseUri,String pathUri,int statuscode) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        String jsonOutput = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requesBody);
        Response res = RestAssured.given()
                .baseUri(baseUri)
                .contentType("Application/json")
                .when()
                .body(jsonOutput)
                .post(pathUri)
                .then()
                .statusCode(statuscode)
                .extract().response();
        return res;
    }
}
