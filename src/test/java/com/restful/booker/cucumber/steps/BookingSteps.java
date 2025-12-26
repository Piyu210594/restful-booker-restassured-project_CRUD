package com.restful.booker.cucumber.steps;

import com.restful.booker.utils.TestUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.Serenity;

public class BookingSteps extends TestUtils {

    static int bookingID;

    @Steps
    com.restful.booker.bookinginfo.BookingSteps steps;

    private String firstname;
    private String lastname;

    @Given("Booking application is running")
    public void bookingApplicationIsRunning() {
        // Optional health check
    }

    @When("I create a new booking for given data firstname {string} lastname {string} totalprice {string} depositpaid {string} additionalneeds {string} with random checking checkout date")
    public void createNewBooking(
            String firstNameParam,
            String lastNameParam,
            String totalPriceParam,
            String depositPaidParam,
            String additionalNeeds) {

        boolean depositPaid = Boolean.parseBoolean(depositPaidParam);
        int totalPrice = Integer.parseInt(totalPriceParam);

        // Generate unique firstname & lastname
        firstname = getRandomValue() + firstNameParam;
        lastname = getRandomValue() + lastNameParam;

        ValidatableResponse response = steps.createBooking(
                firstname,
                lastname,
                totalPrice,
                depositPaid,
                additionalNeeds
        );

        response.log().all().statusCode(200);

        Serenity.recordReportData()
                .withTitle("Booking Created")
                .andContents("Booking created with firstname: " + firstname + ", lastname: " + lastname);
    }

    @Then("I verify that the booking created successfully for person {string} and check the booking id")
    public void verifyBookingIsCreated(String expectedFirstName) {

        Response response = steps.getBookingByFirstName(firstname);
        bookingID = response.jsonPath().getInt("[0].bookingid");

        Serenity.recordReportData()
                .withTitle("Booking ID")
                .andContents("Retrieved booking ID: " + bookingID + " for firstname: " + expectedFirstName);
    }

    @And("I update the existing booking with new information firstname {string} lastname {string} totalprice {string} depositpaid {string} additionalneeds {string}")
    public void updateBooking(
            String firstNameParam,
            String newLastNameParam,
            String totalPriceParam,
            String depositPaidParam,
            String additionalNeedsParam) {

        boolean depositPaid = Boolean.parseBoolean(depositPaidParam);
        int totalPrice = Integer.parseInt(totalPriceParam);

        // Update local variable
        String updatedFirstname = getRandomValue() + firstNameParam;
        System.out.println("Before Update"+updatedFirstname);
        System.out.println("-----Booking ID is-----:" +bookingID);

        ValidatableResponse response = steps.updateBooking(
                bookingID,
                updatedFirstname,
                newLastNameParam,
                totalPrice,
                depositPaid,
                additionalNeedsParam
        );
        response.log().all().statusCode(200);
        // Refresh bookingID using updated firstname
        System.out.println("After Update"+updatedFirstname);
        Response responseNew = steps.getBookingByFirstName(updatedFirstname);
        System.out.println(response);
        bookingID = responseNew.jsonPath().getInt("[0].bookingid");


        Serenity.recordReportData()
                .withTitle("Booking Updated")
                .andContents("Booking updated. New firstname: " + firstname + ", bookingID: " + bookingID);
    }

    @And("I delete recently created booking for person {string}")
    public void deleteBooking(String firstName) {

        steps.deleteBooking(bookingID).statusCode(204);

        Response response = steps.getBookingByID(bookingID);
        response.then().log().all().statusCode(404);

        Serenity.recordReportData()
                .withTitle("Booking Deleted")
                .andContents("Deleted booking ID: " + bookingID + " for firstname: " + firstName);
    }

    @Then("The booking is deleted successfully from the application")
    public void verifyBookingIsDeleted() {
        // Optional: additional assertion
    }
}
