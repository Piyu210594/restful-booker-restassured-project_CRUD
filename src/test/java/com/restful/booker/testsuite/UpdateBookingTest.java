package com.restful.booker.testsuite;

import com.restful.booker.constants.EndPoints;
import com.restful.booker.model.BookingDatesPojo;
import com.restful.booker.model.BookingPojo;
import com.restful.booker.testbase.TestBase;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.Matchers.equalTo;

public class UpdateBookingTest extends TestBase {
    static ValidatableResponse response;
    @Before
    public void updateSingleBooking() {

        BookingDatesPojo bookingDates = new BookingDatesPojo();
        bookingDates.setCheckin("2018-01-01");
        bookingDates.setCheckout("2019-01-01");

        BookingPojo bookingPojo = new BookingPojo();
        bookingPojo.setFirstname("Priyanka");
        bookingPojo.setLastname("Mahida");
        bookingPojo.setTotalprice(133);
        bookingPojo.setDepositpaid(false);
        bookingPojo.setBookingdates(bookingDates);
        bookingPojo.setAdditionalneeds("Breakfast");

        response = SerenityRest.given()
                .pathParam("bookingID",1854)
                .contentType(ContentType.JSON)
                .cookie("token", "1b2d3b0f1b34449")
                .log().all()
                .body(bookingPojo)
                .when()
                .put(EndPoints.UPDATE_BOOKING_BY_ID)
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    public void verifyBookingUpdateResponse() {
        System.out.println(response);
        response.body("firstname", equalTo("Priyanka"))
                .body("lastname", equalTo("Mahida"))
                .body("totalprice", equalTo(133))
                .body("depositpaid", equalTo(false))
                .body("bookingdates.checkin", equalTo("2018-01-01"))
                .body("bookingdates.checkout", equalTo("2019-01-01"))
                .body("additionalneeds", equalTo("Breakfast"));
    }
}
