package tests;

import org.junit.jupiter.api.*;
import pages.SignUpPage;
import utils.TestData;

import static org.assertj.core.api.Assertions.*;

/**
 * Test class for Sign Up functionality
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SignUpTest extends BaseTest {

    private SignUpPage signUpPage;

    @Test
    @Order(1)
    @DisplayName("Verify Sign Up Page Elements")
    public void testSignUpPageElements() {
        signUpPage = homePage.clickSignUp();

        assertThat(signUpPage.isSignUpModalVisible()).isTrue();
        assertThat(signUpPage.getModalTitle()).isEqualTo("Sign up");
        assertThat(signUpPage.isUsernameFieldVisible()).isTrue();
        assertThat(signUpPage.isPasswordFieldVisible()).isTrue();
        assertThat(signUpPage.isSignUpButtonVisible()).isTrue();
    }

    @Test
    @Order(2)
    @DisplayName("Sign Up with Valid Credentials (Runtime)")
    public void testSignUpWithValidCredentials() {

        // 🔥 generate user unik
        String username = "user_" + System.currentTimeMillis();
        String password = "testpass123";

        signUpPage = homePage.clickSignUp();
        String alertText = signUpPage.signUp(username, password);

        assertThat(alertText)
                .containsIgnoringCase("Sign up successful");

        // 🔥 SIMPAN UNTUK LOGIN TEST
        TestData.RUNTIME_USERNAME = username;
        TestData.RUNTIME_PASSWORD = password;

        System.out.println("✓ Runtime user saved:");
        System.out.println("USERNAME = " + username);
        System.out.println("PASSWORD = " + password);
    }

    @Test
    @Order(3)
    @DisplayName("Sign Up with Existing Username")
    public void testSignUpWithExistingUsername() {

        String username = "duplicate_" + System.currentTimeMillis();
        String password = "testpass123";

        signUpPage = homePage.clickSignUp();
        signUpPage.signUp(username, password);
        sleep(1000);

        signUpPage = homePage.clickSignUp();
        String alertText = signUpPage.signUp(username, password);

        assertThat(alertText)
                .containsIgnoringCase("already exist");
    }

    @Test
    @Order(4)
    @DisplayName("Sign Up with Empty Username")
    public void testSignUpWithEmptyUsername() {

        signUpPage = homePage.clickSignUp();
        signUpPage.enterPassword("password");
        signUpPage.clickSignUpButton();
        sleep(1000);

        assertThat(signUpPage.getAlertText()).isNotEmpty();
        signUpPage.acceptAlert();
    }

    @Test
    @Order(5)
    @DisplayName("Sign Up with Empty Password")
    public void testSignUpWithEmptyPassword() {

        signUpPage = homePage.clickSignUp();
        signUpPage.enterUsername("testuser");
        signUpPage.clickSignUpButton();
        sleep(1000);

        assertThat(signUpPage.getAlertText()).isNotEmpty();
        signUpPage.acceptAlert();
    }

    @Test
    @Order(6)
    @DisplayName("Close Sign Up Modal")
    public void testCloseSignUpModal() {

        signUpPage = homePage.clickSignUp();
        assertThat(signUpPage.isSignUpModalVisible()).isTrue();

        signUpPage.clickClose();
        sleep(500);

        assertThat(homePage.isSignUpLinkVisible()).isTrue();
    }
}
