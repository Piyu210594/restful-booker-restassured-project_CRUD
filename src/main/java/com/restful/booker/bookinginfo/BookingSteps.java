package com.restful.booker.bookinginfo;

import com.restful.booker.constants.EndPoints;
import com.restful.booker.model.BookingDatesPojo;
import com.restful.booker.model.BookingPojo;
import com.restful.booker.utils.TestUtils;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

public class BookingSteps {

        @Step
        public ValidatableResponse createBooking(String firstNameParam, String lastNameParam, int totalPrice, boolean depositPaid, String additionalNeeds) {
            BookingDatesPojo bookingDates = new BookingDatesPojo();
            bookingDates.setCheckin(TestUtils.generateCheckInDate());
            bookingDates.setCheckout(TestUtils.generateCheckOutDate(bookingDates.getCheckin()));

            BookingPojo bookingPojo = new BookingPojo();
            bookingPojo.setFirstname(firstNameParam);
            bookingPojo.setLastname(lastNameParam);
            bookingPojo.setTotalprice(totalPrice);
            bookingPojo.setDepositpaid(depositPaid);
            bookingPojo.setBookingdates(bookingDates);
            bookingPojo.setAdditionalneeds(additionalNeeds);

            return SerenityRest.given()
                    .header("Content-Type", "application/json")
                    .when()
                    .body(bookingPojo)
                    .post()
                    .then();
        }

        @Step
        public Response getBookingByFirstName(String firstName) {
            return SerenityRest.given()
                    .auth().basic("admin", "password123")
                    .queryParam("firstname", firstName)
                    .when()
                    .get()
                    .then()
                    .statusCode(200)
                    .extract().response();
        }

        @Step
        public Response getBookingByID(int bookingid) {
            return SerenityRest.given()
                    .pathParam("bookingid", bookingid)
                    .when()
                    .get(EndPoints.GET_SINGLE_BOOKING_BY_ID)
                    .then()
                    .statusCode(200)
                    .extract()
                    .response();
        }

        @Step
        public ValidatableResponse updateBooking(int bookingID, String firstname, String lastname, int totalPrice, boolean depositPaid, String additionalNeeds) {
            BookingDatesPojo bookingDates = new BookingDatesPojo();
            bookingDates.setCheckin(TestUtils.generateCheckInDate());
            bookingDates.setCheckout(TestUtils.generateCheckOutDate(bookingDates.getCheckin()));

            BookingPojo bookingPojo = new BookingPojo();
            bookingPojo.setFirstname(firstname);
            bookingPojo.setLastname(lastname);
            bookingPojo.setTotalprice(totalPrice);
            bookingPojo.setDepositpaid(depositPaid);
            bookingPojo.setBookingdates(bookingDates);
            bookingPojo.setAdditionalneeds(additionalNeeds);
            return SerenityRest.given()
                    .header("Content-Type", "application/json")
                    .auth().basic("admin", "password123")
                    .pathParam("bookingID", bookingID)
                    .when()
                    .body(bookingPojo)
                    .put(EndPoints.UPDATE_BOOKING_BY_ID)
                    .then();
        }

        @Step
        public ValidatableResponse deleteBooking(int bookingID) {
            return SerenityRest.given()
                    .pathParam("bookingid", bookingID)
                    .when()
                    .delete(EndPoints.DELETE_BOOKING_BY_ID)
                    .then();
        }

    }


