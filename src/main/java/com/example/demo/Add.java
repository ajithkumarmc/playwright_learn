package com.example.demo;

import com.microsoft.playwright.*;

public class Add {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false));

        Page page = browser.newPage();

        // Open WebMath addition page
        page.navigate("https://www.webmath.com/add.html");

        // Enter first number
        page.locator("input[name='a']").fill("15");

        // Enter second number
        page.locator("input[name='b']").fill("25");

        // Click Add button
        page.locator("input[value='Add']").click();

        // Wait for result page
        page.waitForTimeout(5000);

        // Print page title (example output check)
        System.out.println("Page Title: " + page.title());

        page.waitForTimeout(10000);

        browser.close();
        playwright.close();
    }
}