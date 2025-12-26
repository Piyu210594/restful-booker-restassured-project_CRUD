package com.restful.booker.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;


public class TestUtils {
    private static final Random RANDOM = new Random();
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static String getRandomValue(){
        Random random = new Random();
        int randomInt = random.nextInt(100000);
        return Integer.toString(randomInt);
    }

    // Generate a random future check-in date (within next 7 days)
    public static String generateCheckInDate() {
        int daysAhead = RANDOM.nextInt(7); // 0–6 days from today
        LocalDate checkIn = LocalDate.now().plusDays(daysAhead);
        return checkIn.format(DATE_FORMATTER);
    }

    // Generate a random check-out date (2–5 days after check-in)
    public static String generateCheckOutDate(String checkInDateStr) {
        LocalDate checkIn = LocalDate.parse(checkInDateStr, DATE_FORMATTER);
        int stayDuration = 2 + RANDOM.nextInt(4); // 2–5 days
        LocalDate checkOut = checkIn.plusDays(stayDuration);
        return checkOut.format(DATE_FORMATTER);
    }

}