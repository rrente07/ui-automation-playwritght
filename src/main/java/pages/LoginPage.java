package pages;

import base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {

    private Locator usernameField;
    private Locator passwordField;
    private Locator loginButton;
    private Locator errorMessage;

    public LoginPage(Page page) {
        super(page);
        // Inicializamos los locators usando ID y data-test
        usernameField = page.locator("#user-name");
        passwordField = page.locator("#password");
        loginButton   = page.locator("#login-button");
        errorMessage  = page.locator("h3[data-test='error']");
    }

    public void navigate() {
        page.navigate("https://www.saucedemo.com/");
    }

    public void login(String user, String pass) {
        usernameField.fill(user);
        passwordField.fill(pass);
        loginButton.click();
    }

    public String getErrorMessage() {
        return errorMessage.textContent();
    }

}




