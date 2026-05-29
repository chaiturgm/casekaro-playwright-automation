
package pages;

import com.microsoft.playwright.Page;

public class CartPage {

    private final Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public void validateCartItems() {

        boolean visible = page.locator("text=FRIENDS").first().isVisible();

        if (visible) {

            System.out.println("Cart items validated successfully");

        } else {

            System.out.println("Cart validation failed");
        }
    }
}
