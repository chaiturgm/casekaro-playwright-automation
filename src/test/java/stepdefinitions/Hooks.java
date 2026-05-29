
package stepdefinitions;

import com.microsoft.playwright.*;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;

    @Before
    public void setup() {

        System.out.println("HOOKS RUNNING");

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000)
        );

        context = browser.newContext();

        page = context.newPage();

        System.out.println("BROWSER OPENED");
    }

    @After
    public void tearDown() {

        if(page != null)
            page.close();

        if(context != null)
            context.close();

        if(browser != null)
            browser.close();

        if(playwright != null)
            playwright.close();
    }
}
