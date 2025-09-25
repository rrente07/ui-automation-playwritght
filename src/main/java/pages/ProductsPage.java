package pages;

import base.BasePage;
import com.microsoft.playwright.Page;

public class ProductsPage extends BasePage {

    private String inventoryItem = ".inventory_item";
    private String addToCartButton = "button[id^='add-to-cart']";
    private String cartIcon = ".shopping_cart_link";

    public ProductsPage(Page page) {
        super(page);
    }

    public boolean isLoaded() {
        return page.isVisible(".title") && page.textContent(".title").equals("Products");
    }

    public void addFirstProductToCart() {
        page.click(addToCartButton);
    }

    public void goToCart() {
        page.click(cartIcon);
    }
}
