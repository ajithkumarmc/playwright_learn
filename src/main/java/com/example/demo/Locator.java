package com.example.demo;

import com.microsoft.playwright.*;

public class Locator {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false));

        Page page = browser.newPage();

        // Open DemoQA Text Box page
        page.navigate("https://demoqa.com/text-box");

        // Fill input fields
        page.locator("#userName").type("Ajith Kumar");
        page.locator("#userEmail").type("ajith@test.com");
        page.locator("#currentAddress").fill("Chennai, India");

        // Click submit button
        page.locator("#submit").click();

        // Capture output
        String nameOutput = page.locator("#name").textContent();

        System.out.println("Output Displayed: " + nameOutput);

        // Wait to see result
       // page.waitForTimeout(10000);

       // browser.close();
       // playwright.close();
    }
}