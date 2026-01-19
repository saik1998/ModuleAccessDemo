package com.example.moduleaccessdemo;

public class Module {

    private String id;
    private String title;

    private boolean requiresConsent;

    public String getId() { return id; }
    public String getTitle() { return title; }
    public boolean isRequiresConsent() {
        return requiresConsent;
    }

}
