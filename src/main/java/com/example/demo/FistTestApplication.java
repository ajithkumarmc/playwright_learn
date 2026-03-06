package com.example.demo;

import com.microsoft.playwright.*;

public class FistTestApplication {

	public static void main(String[] args) {

		try (Playwright playwright = Playwright.create()) {

			Browser browser = playwright.chromium().launch(
					new BrowserType.LaunchOptions()
							.setHeadless(false).setChannel("chrome"));

			Page page = browser.newPage();

			page.navigate("https://www.google.com/");

			System.out.println("Page Title: " + page.title());
			System.out.println("Page URL :" + page.url());

			page.waitForTimeout(10000);
		}
	}
}