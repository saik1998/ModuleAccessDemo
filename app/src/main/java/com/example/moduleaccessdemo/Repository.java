package com.example.moduleaccessdemo;

import com.google.gson.Gson;

public class Repository {

    public ApiResponse getMockResponse() {

        // ✅ Dynamic Cooling Period (Always active for 3 minutes from app open)
        long now = System.currentTimeMillis();
        long coolingStartMillis = now - (30 * 1000);       // started 30 seconds ago
        long coolingEndMillis = now + (3 * 60 * 1000);     // ends in 3 minutes

        String coolingStart = DateTimeUtils.toIsoUtc(coolingStartMillis);
        String coolingEnd = DateTimeUtils.toIsoUtc(coolingEndMillis);

        String json = "{\n" +
                "  \"user\": {\n" +
                "    \"userType\": \"active\",\n" +
                "    \"coolingStartTime\": \"" + coolingStart + "\",\n" +
                "    \"coolingEndTime\": \"" + coolingEnd + "\",\n" +
                "    \"accessibleModules\": [\"payments\", \"account_info\"]\n" +
                "  },\n" +
                "  \"modules\": [\n" +
                "    {\"id\": \"payments\", \"title\": \"Payments\", \"requiresConsent\": true},\n" +
                "    {\"id\": \"account_info\", \"title\": \"Account Info\", \"requiresConsent\": false},\n" +
                "    {\"id\": \"consent_center\", \"title\": \"Consent Center\", \"requiresConsent\": true}\n" +
                "  ]\n" +
                "}";

        return new Gson().fromJson(json, ApiResponse.class);
    }

//    public ApiResponse getMockResponse() {
//        String json = "{\n" +
//                "  \"user\": {\n" +
//                "    \"userType\": \"active\",\n" +
//                "    \"coolingStartTime\": \"2025-07-16T13:55:00Z\",\n" +
//                "    \"coolingEndTime\": \"2025-07-16T14:00:00Z\",\n" +
//                "    \"accessibleModules\": [\"payments\", \"account_info\"]\n" +
//                "  },\n" +
//                "  \"modules\": [\n" +
//                "    {\"id\": \"payments\", \"title\": \"Payments\", \"requiresConsent\": true},\n" +
//                "    {\"id\": \"account_info\", \"title\": \"Account Info\", \"requiresConsent\": false},\n" +
//                "    {\"id\": \"consent_center\", \"title\": \"Consent Center\", \"requiresConsent\": true}\n" +
//                "  ]\n" +
//                "}";
//
//        return new Gson().fromJson(json, ApiResponse.class);
//    }

}
