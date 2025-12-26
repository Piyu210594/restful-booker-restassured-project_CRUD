package com.restful.booker.testsuite;

import com.restful.booker.constants.EndPoints;
import com.restful.booker.testbase.TestBase;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;
import org.junit.Test;

public class DeleteBookingTest extends TestBase {
    @Test
    public void deleteSingleBooking(){
        Response response= SerenityRest.given()
                .pathParam("bookingID",674)
                .contentType(ContentType.JSON)
                .cookie("token", "4815d1134f913ab")
                .when()
                .delete(EndPoints.DELETE_BOOKING_BY_ID);
        response.then().log().all().statusCode(201);

        // Validate plain text response
        String responseBody = response.asString();
        Assert.assertEquals("Created", responseBody);
    }
}
