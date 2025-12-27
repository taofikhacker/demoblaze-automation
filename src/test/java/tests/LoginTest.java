package tests;

import org.junit.jupiter.api.*;
import pages.LoginPage;
import utils.TestData;

import static org.assertj.core.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    private static final String USERNAME = TestData.ValidUsers.USERNAME;
    private static final String PASSWORD = TestData.ValidUsers.PASSWORD;

    @Test
    @Order(1)
    @DisplayName("Verify Login Page Elements")
    void verifyLoginPageElements() {
        loginPage = homePage.clickLogin();

        assertThat(loginPage.isLoginModalVisible()).isTrue();
        assertThat(loginPage.getModalTitle()).isEqualTo("Log in");
        assertThat(loginPage.isUsernameFieldVisible()).isTrue();
        assertThat(loginPage.isPasswordFieldVisible()).isTrue();
        assertThat(loginPage.isLoginButtonVisible()).isTrue();
    }

    @Test
    @Order(2)
    @DisplayName("Login with Valid Credentials")
    void loginWithValidCredentials() {

        loginPage = homePage.clickLogin();
        loginPage.login(USERNAME, PASSWORD);
        sleep(1500);

        // 🔥 jika alert muncul → login gagal
        if (loginPage.isAlertPresent()) {
            String alert = loginPage.getAlertMessageIfPresent();
            loginPage.acceptAlertIfPresent();
            fail("Login gagal: " + alert);
        }

        // validasi login sukses
        assertThat(homePage.isLogoutLinkVisible()).isTrue();
    }

    @Test
    @Order(3)
    @DisplayName("Login with Invalid Username")
    void loginWithInvalidUsername() {

        loginPage = homePage.clickLogin();
        loginPage.login("invalid_" + System.currentTimeMillis(), PASSWORD);
        sleep(1000);

        assertThat(loginPage.isAlertPresent()).isTrue();
        loginPage.acceptAlertIfPresent();
    }

    @Test
    @Order(4)
    @DisplayName("Login with Wrong Password")
    void loginWithWrongPassword() {

        loginPage = homePage.clickLogin();
        loginPage.login(USERNAME, "salahpassword");
        sleep(1000);

        assertThat(loginPage.isAlertPresent()).isTrue();
        loginPage.acceptAlertIfPresent();
    }

    @Test
    @Order(5)
    @DisplayName("Login with Empty Username")
    void loginWithEmptyUsername() {

        loginPage = homePage.clickLogin();
        loginPage.enterPassword(PASSWORD);
        loginPage.clickLoginButton();
        sleep(1000);

        assertThat(loginPage.isAlertPresent()).isTrue();
        loginPage.acceptAlertIfPresent();
    }

    @Test
    @Order(6)
    @DisplayName("Login with Empty Password")
    void loginWithEmptyPassword() {

        loginPage = homePage.clickLogin();
        loginPage.enterUsername(USERNAME);
        loginPage.clickLoginButton();
        sleep(1000);

        assertThat(loginPage.isAlertPresent()).isTrue();
        loginPage.acceptAlertIfPresent();
    }
}
