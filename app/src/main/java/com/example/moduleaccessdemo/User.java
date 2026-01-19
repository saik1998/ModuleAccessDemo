package com.example.moduleaccessdemo;

import java.util.List;

public class User {

    private String userType;
    private String coolingStartTime;
    private String coolingEndTime;
    private List<String> accessibleModules;

    public String getUserType() { return userType; }
    public String getCoolingStartTime() { return coolingStartTime; }
    public String getCoolingEndTime() { return coolingEndTime; }
    public List<String> getAccessibleModules() { return accessibleModules; }
}
