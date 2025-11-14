package com.bs.smartjobs.securohr.util;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import static com.bs.smartjobs.securohr.util.AppConstants.DATEPATTERNS;

@Slf4j
public enum AppUtils {
    INSTANCE;

    public LocalDate stringToDate(String dateString) {
        LocalDate s2d = null;
        for (String datePattern: DATEPATTERNS) {
            s2d = parseDate(dateString, datePattern);
            if (null != s2d) {
                break;
            }
        }

        if ( null == s2d ) {
            log.error("Error parsing date string: Incompatible date format specified");
        }

        return s2d;
    }

    private LocalDate parseDate(String dateString, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        LocalDate localDate = null;
        try {
            localDate = LocalDate.parse(dateString, formatter);
        } catch (DateTimeParseException ignored) { }
        return localDate;
    }
}
