package stepdefinitions;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.Locator;

import io.cucumber.java.en.*;

public class CaseKaroSteps {

    Page page = Hooks.page;

    @Given("User opens CaseKaro website")
    public void userOpensCaseKaroWebsite() {

        page = Hooks.page;

        page.navigate("https://casekaro.com/");
    }

    @When("User clicks Mobile Covers")
    public void userClicksMobileCovers() {

        Hooks.page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Mobile Covers")
        ).click();
    }
@When("User searches iPhone 16 Pro")
public void userSearchesIPhone16Pro() {

    Hooks.page.getByRole(
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Search")
    ).click();

    Hooks.page.getByRole(
            AriaRole.COMBOBOX,
            new Page.GetByRoleOptions().setName("Search")
    ).fill("iPhone 16 Pro");
}

@And("User selects iPhone 16 Pro suggestion")
public void userSelectsIPhone16ProSuggestion() {

    Hooks.page.getByRole(
            AriaRole.LINK,
            new Page.GetByRoleOptions()
                    .setName("iphone 16 pro")
                    .setExact(true)
    ).click();
}

@And("User selects first product")
public void userSelectsFirstProduct() {

    Locator products = Hooks.page.locator("a.full-unstyled-link");

    int count = products.count();

    for (int i = 0; i < count; i++) {

        Locator product = products.nth(i);

        if (product.isVisible()) {

            product.click();

            System.out.println("Visible product clicked");

            break;
        }
    }
}

@And("User adds Hard material")
public void userAddsHardMaterial() {

    Hooks.page.getByText("Hard Variant sold out or")
            .click();

    Hooks.page.locator("#ProductSubmitButton-template--19082852040822__main")
            .click();

    Hooks.page.getByRole(
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Close")
    ).click();

    System.out.println("Hard material added");
}

@And("User adds Glass material")
public void userAddsGlassMaterial() {

    Hooks.page.getByText("Glass Variant sold out or")
            .click();

    Hooks.page.locator("#ProductSubmitButton-template--19082852040822__main")
            .click();

    Hooks.page.getByRole(
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Close")
    ).click();

    System.out.println("Glass material added");
}

@And("User adds Soft material")
public void userAddsSoftMaterial() {

    Hooks.page.getByText(
            "Soft Variant sold out or unavailable",
            new Page.GetByTextOptions().setExact(true)
    ).click();

    Hooks.page.locator("#ProductSubmitButton-template--19082852040822__main")
            .click();

    Hooks.page.getByRole(
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Close")
    ).click();

    System.out.println("Soft material added");
}

@And("User opens cart")
public void userOpensCart() {

    Hooks.page.getByRole(
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Cart 3 items")
    ).click();

    System.out.println("Cart opened");
}
@Then("All materials should be visible in cart")
public void allMaterialsShouldBeVisibleInCart() {

    boolean hardVisible =
            Hooks.page.locator("text=Hard").first().isVisible();

    boolean softVisible =
            Hooks.page.locator("text=Soft").first().isVisible();

    boolean glassVisible =
            Hooks.page.locator("text=Glass").first().isVisible();

    System.out.println("Hard Visible: " + hardVisible);
    System.out.println("Soft Visible: " + softVisible);
    System.out.println("Glass Visible: " + glassVisible);
}


@And("Print all product details")
public void printAllProductDetails() {

    Locator cartItems = Hooks.page.locator(".cart-item");

    int count = cartItems.count();

    System.out.println("\n===== PRODUCT DETAILS =====\n");

    for (int i = 0; i < count; i++) {

        Locator item = cartItems.nth(i);

        // Product Name
        String productName =
                item.locator(".cart-item__name").first().textContent().trim();

        // Price
        String price =
                item.locator(".price").first().textContent().trim();

        // Material
        String material =
                item.locator("text=Material:")
                        .locator("xpath=following-sibling::*")
                        .first()
                        .textContent()
                        .trim();

        // Product Link
        String link =
                item.locator(".cart-item__name")
                        .first()
                        .getAttribute("href");

        System.out.println("Product : " + productName);
        System.out.println("Material: " + material);
        System.out.println("Price   : " + price);
        System.out.println("Link    : https://casekaro.com" + link);

        System.out.println("\n-------------------------\n");
    }
}



}
