package com.creatio.crm.framework.ai.commons;

import io.restassured.response.Response;
import org.json.JSONObject;

public class LLMTest {

    public static void main(String[] args) {
        String prompt = "What is 2+2?";
        String response = LLM.response(prompt);
        System.out.println(response);
    }
}
