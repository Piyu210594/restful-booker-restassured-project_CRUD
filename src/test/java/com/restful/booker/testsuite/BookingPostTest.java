package com.restful.booker.testsuite;

import com.restful.booker.model.BookingDatesPojo;
import com.restful.booker.model.BookingPojo;
import com.restful.booker.testbase.TestBase;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@RunWith(SerenityRunner.class)
public class BookingPostTest extends TestBase {

        static ValidatableResponse response;

        @Before
        public void createBooking() {

            BookingDatesPojo bookingDates = new BookingDatesPojo();
            bookingDates.setCheckin("2018-01-01");
            bookingDates.setCheckout("2019-01-01");

            BookingPojo bookingPojo = new BookingPojo();
            bookingPojo.setFirstname("Piyu");
            bookingPojo.setLastname("Mahida");
            bookingPojo.setTotalprice(123);
            bookingPojo.setDepositpaid(true);
            bookingPojo.setBookingdates(bookingDates);
            bookingPojo.setAdditionalneeds("Breakfast");

            response = SerenityRest.given()
                    .contentType(ContentType.JSON)
                    .log().all()
                    .body(bookingPojo)
                    .when()
                    .post()
                    .then()
                    .log().all()
                    .statusCode(200);
            System.out.println(response);
        }

    @Test
    public void verifyBookingResponse() {
        response.body("bookingid", notNullValue())
                .body("booking.firstname", equalTo("Piyu"))
                .body("booking.lastname", equalTo("Mahida"))
                .body("booking.totalprice", equalTo(123))
                .body("booking.depositpaid", equalTo(true))
                .body("booking.bookingdates.checkin", equalTo("2018-01-01"))
                .body("booking.bookingdates.checkout", equalTo("2019-01-01"))
                .body("booking.additionalneeds", equalTo("Breakfast"));
    }




}

