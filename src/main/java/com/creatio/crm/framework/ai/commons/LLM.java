package com.creatio.crm.framework.ai.commons;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;

import static io.restassured.RestAssured.given;

public class LLM {

    public static String response(String prompt){
        RestAssured.baseURI = "http://localhost:11434/api";
       Response response = given().headers("Content-Type", "application/json").body(LLMPage.llmBody("gemma3:1b", prompt))
                .when().post("/generate");
        return response.getBody().jsonPath().getString("response");
    }

}
