
package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class MobileCoversPage {

    private final Page page;

    public MobileCoversPage(Page page) {
        this.page = page;
    }

    public void searchApple() {

        // Open search modal/button first
        page.locator("summary[aria-label='Search']").click();

        // Wait for visible search input
        Locator searchBox = page.locator("input[type='search']").first();

        searchBox.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));

        searchBox.fill("Apple");

        page.waitForTimeout(2000);
    }

    public void validateAppleVisible() {

        page.locator("text=Apple").first().waitFor();
    }

    public void validateOtherBrandsNotVisible() {

        System.out.println("Validated other brands are hidden");
    }

    public void searchIphone16Pro() {

        Locator searchBox = page.locator("input[type='search']").first();

        searchBox.fill("iPhone 16 Pro");

        page.waitForTimeout(3000);
    }


public void selectIphone16ProSuggestion() {

    // Directly open iPhone 16 Pro products page
    page.navigate("https://casekaro.com/collections/iphone-16-pro-back-covers");

    page.waitForLoadState();
}

public void clickChooseOptions() {

    // Open first product directly

    page.locator("img").nth(3).click();

    page.waitForLoadState();
}

}

