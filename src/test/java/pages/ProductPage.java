
package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProductPage {

    private final Page page;

    public ProductPage(Page page) {
        this.page = page;
    }

    public void searchIphone16Pro() {

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Search"))
                .click();

        page.getByRole(AriaRole.COMBOBOX,
                new Page.GetByRoleOptions().setName("Search"))
                .fill("iPhone 16 Pro");

        page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions()
                        .setName("iphone 16 pro")
                        .setExact(true))
                .click();
    }

    public void selectProduct() {

        page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions()
                        .setName("FRIENDS iPhone 16 Pro Back"))
                .click();
    }

    public void addHardVariant() {

        page.locator("#ProductSubmitButton-template--19082852040822__main")
                .click();

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Close"))
                .click();

        System.out.println("Hard Variant Added");
    }

    public void addSoftVariant() {

        page.getByText("Soft Variant sold out or unavailable",
                new Page.GetByTextOptions().setExact(true))
                .click();

        page.locator("#ProductSubmitButton-template--19082852040822__main")
                .click();

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Close"))
                .click();

        System.out.println("Soft Variant Added");
    }

    public void addGlassVariant() {

        page.getByText("Glass Variant sold out or")
                .click();

        page.locator("#ProductSubmitButton-template--19082852040822__main")
                .click();

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Close"))
                .click();

        System.out.println("Glass Variant Added");
    }

    public void openCart() {

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Cart 3 items"))
                .click();
    }

    public void printProductDetails() {

        System.out.println("Current URL: " + page.url());
    }
}
