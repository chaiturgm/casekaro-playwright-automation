
package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {

    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void clickMobileCovers() {

        page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions()
                        .setName("Mobile Covers"))
                .click();
    }
}
