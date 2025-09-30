package com.basic;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;

public class Setup {
    public static Playwright playwright;
    public static APIRequestContext request;

    public static void initialize() {
        playwright = Playwright.create();
        request = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL("https://data.rcsb.org/rest/v1/core/")
        );
    }

    public static void cleanup() {
        playwright.close();
    }
}
