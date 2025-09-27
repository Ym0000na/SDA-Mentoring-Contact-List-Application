package tests;

import com.github.javafaker.Faker;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddContactPage;
import pages.ContactListPage;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.Driver;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CLAppTest {

    @Test
    void getDriverTest(){
        LoginPage loginPage = new LoginPage();
        ContactListPage contactListPage = new ContactListPage();
        AddContactPage addContactPage = new AddContactPage();
        Faker faker = new Faker();
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));

//        Test Scenario:
//        1. Navigate to the application
        Driver.getDriver().get(ConfigReader.getProperty("cl_url"));

//        2. Create a new user account
//        3. Login with the created user
        loginPage.signup.click();
        loginPage.signUp(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.internet().emailAddress(),
                faker.internet().password());

        Assert.assertTrue(contactListPage.logout.isDisplayed()); // Assert successful user registration

//        4. Add 5 different contacts
        for (int i = 0; i<5; i++){
            Driver.getDriver().navigate().refresh();
            contactListPage.addContact.click();

            addContactPage.addContact(faker.name().firstName(),
                    faker.name().lastName(),
                    new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(faker.date().birthday()),
                    faker.internet().emailAddress(),
                    faker.phoneNumber().cellPhone().replaceAll("[^0-9]", ""),
                    faker.address().streetAddress(),
                    faker.address().streetAddress(),
                    faker.address().city(),
                    faker.address().state(),
                    faker.address().zipCode(),
                    faker.country().name());

            // Verify each contact is added correctly
            wait.until(ExpectedConditions.visibilityOf(contactListPage.addContact));
            Assert.assertTrue(contactListPage.addContact.isDisplayed());
        }

//        5. Assert that all contacts are properly added and displayed
        int rowCount = contactListPage.dataCount.size();
        Assert.assertEquals(rowCount, 5, "You didn't add 5 contacts");



    }
}
