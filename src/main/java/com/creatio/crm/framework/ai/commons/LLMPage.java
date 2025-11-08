package com.creatio.crm.framework.ai.commons;

import org.json.JSONArray;
import org.json.JSONObject;

public class LLMPage {

    public static String llmBody(String modelName, String prompt){
        JSONObject requestBody = new JSONObject();
        requestBody.put("model", modelName);
        requestBody.put("prompt", prompt);
        requestBody.put("stream", false);
        JSONObject format = new JSONObject();
        format.put("type", "integer");
        JSONObject properties = new JSONObject();
        JSONObject output = new JSONObject();
        output.put("type", "string");
        properties.put("output", output);
        format.put("properties", properties);
        format.put("required", new JSONArray().put("output"));
        requestBody.put("format", format);
        return requestBody.toString();
    }



}
