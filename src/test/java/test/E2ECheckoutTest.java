package test;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class E2ECheckoutTest extends BaseTest {

    @Test
    void completePurchaseFlow() {
        // Login
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigate();
        loginPage.login("standard_user", "secret_sauce");

        // Products
        ProductsPage productsPage = new ProductsPage(page);
        assertTrue(productsPage.isLoaded());
        productsPage.addFirstProductToCart();
        productsPage.goToCart();

        // Cart
        CartPage cartPage = new CartPage(page);
        assertTrue(cartPage.isLoaded());
        cartPage.checkout();

        // Checkout Info
        CheckoutPage checkoutPage = new CheckoutPage(page);
        checkoutPage.fillUserInfo("Rosa", "Labrada", "12345");

        // Overview
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(page);
        overviewPage.finishOrder();

        // Complete
        CheckoutCompletePage completePage = new CheckoutCompletePage(page);
        assertTrue(completePage.isOrderComplete());
    }
}