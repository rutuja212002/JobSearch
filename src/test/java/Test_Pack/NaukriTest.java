package Test_Pack;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import org.testng.annotations.Test;
import java.util.Arrays;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class NaukriTest {

        @Test()
        public void naukriAutomate() {

                try (Playwright playwright = Playwright.create()) {

                        Browser browser = playwright.chromium().launch(
                                        new BrowserType.LaunchOptions()
                                                        .setHeadless(false)
                                                        .setSlowMo(1000));

                        BrowserContext context = browser.newContext();
                        Page page = context.newPage();

                        // Open Naukri Login
                        page.navigate("https://www.naukri.com/nlogin/login");

                        // ---------------- LOGIN ----------------

                        Locator email = page.getByRole(
                                        AriaRole.TEXTBOX,
                                        new Page.GetByRoleOptions()
                                                        .setName("Enter Email ID / Username"));

                        Locator password = page.getByRole(
                                        AriaRole.TEXTBOX,
                                        new Page.GetByRoleOptions()
                                                        .setName("Enter Password"));

                        String naukriEmail = System.getenv("NAUKRI_EMAIL");
                        String naukriPassword = System.getenv("NAUKRI_PASSWORD");
                        if (naukriEmail == null || naukriEmail.isBlank()
                                        || naukriPassword == null || naukriPassword.isBlank()) {
                                throw new IllegalStateException(
                                                "NAUKRI_EMAIL and NAUKRI_PASSWORD environment variables must be set.");
                        }

                        email.fill(naukriEmail);
                        password.fill(naukriPassword);

                        page.getByRole(
                                        AriaRole.BUTTON,
                                        new Page.GetByRoleOptions()
                                                        .setName("Login")
                                                        .setExact(true))
                                        .click();

                        // Wait for page after login
                        page.waitForLoadState();

                        // ---------------- OPEN PROFILE ----------------

                        Locator menuButton = page.locator(
                                        "//div[@class='nI-gNb-drawer__bars']");

                        menuButton.click();

                        page.getByRole(
                                        AriaRole.LINK,
                                        new Page.GetByRoleOptions()
                                                        .setName("View & Update Profile"))
                                        .click();

                        // ---------------- UPDATE RESUME HEADLINE ----------------

                        Locator editHeadline = page.locator(
                                        "#lazyResumeHead").getByText("editOneTheme");

                        editHeadline.click();

                        Locator resumeHeadline = page.locator("#resumeHeadlineTxt");

                        resumeHeadline.fill(
                                        "Software Engineer | Angular Developer | TypeScript | Java | Spring Boot | REST APIs | Microservices | PostgreSQL");

                        page.getByRole(
                                        AriaRole.BUTTON,
                                        new Page.GetByRoleOptions()
                                                        .setName("Save"))
                                        .click();

                        Locator crossBtn = page.locator(
                                        "xpath=/html/body/div[6]/div[2]/div[1]/span");

                        crossBtn.click();

                        editHeadline.click();

                        resumeHeadline.fill(
                                        "Software Engineer | Angular Developer | TypeScript | Java | Spring Boot | REST APIs | Microservices | PostgreSQL.");

                        page.getByRole(
                                        AriaRole.BUTTON,
                                        new Page.GetByRoleOptions()
                                                        .setName("Save"))
                                        .click();

                        // ---------------- CLOSE POPUP ----------------

                        if (crossBtn.isVisible()) {
                                crossBtn.click();
                        }

                        // ---------------- UPDATE BASIC DETAILS ----------------

                        Locator editBasicDetails = page.locator(
                                        "//div[@class='hdn']//em[contains(text(),'editOneTheme')]");

                        editBasicDetails.click();

                        Locator nameField = page.locator(
                                        "//input[contains(@id,'name')]");

                        nameField.fill("Rutuja Sanjay Modak");

                        page.locator("#saveBasicDetailsBtn").click();

                        editBasicDetails.click();

                        nameField.fill("Rutuja Sanjay Modak");

                        page.locator("#saveBasicDetailsBtn").click();

                        System.out.println(
                                        "********** Profile Updated Successfully ********");

                        // ---------------- LOGOUT ----------------

                        menuButton.click();

                        page.getByText("Logout").click();

                }
        }
}
