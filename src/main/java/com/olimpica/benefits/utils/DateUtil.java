package com.olimpica.benefits.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import static java.time.temporal.ChronoUnit.DAYS;

public class DateUtil {

    public static String localDateToDateString(Long days) {
        LocalDateTime now = LocalDateTime.now().minusDays(days);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

        return now.format(formatter);
    }

    public static String localDateToDateMonthString(Long months) {
        LocalDateTime now = LocalDateTime.now().minusMonths(months);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMM");

        return now.format(formatter);

    }

    public static boolean isValidDateRange(String startDate, String endDate, String pattern, long maxDays) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        try {
            LocalDate start = LocalDate.parse(startDate, formatter);
            LocalDate end = LocalDate.parse(endDate, formatter);

            return !start.isAfter(end) && DAYS.between(start, end) <= maxDays;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

}
