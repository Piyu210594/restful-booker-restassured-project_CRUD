package com.restful.booker.testsuite;

import com.restful.booker.constants.EndPoints;
import com.restful.booker.testbase.TestBase;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.Matchers.equalTo;

public class GetBookingTest extends TestBase {
    static ValidatableResponse response;
    @Before
    public void getAllBookingInfo() {
                response = SerenityRest.given()
                .pathParam("bookingID",102)
                .when()
                .get(EndPoints.GET_SINGLE_BOOKING_BY_ID)
                .then().log().all().statusCode(200);

    }
    @Test
    public void verifyBookingUpdateResponse() {
        System.out.println(response);
        response.body("firstname", equalTo("John"))
                .body("lastname", equalTo("Smith"))
                .body("totalprice", equalTo(111))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2018-01-01"))
                .body("bookingdates.checkout", equalTo("2019-01-01"))
                .body("additionalneeds", equalTo("Breakfast"));
    }
}
