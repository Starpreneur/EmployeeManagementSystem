package org.example.myapp.util;

import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.http.services.Response;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.concurrent.TimeUnit;


public final class DateUtil {

    private DateUtil(){

    }

    public static String formatDateToString(Date date){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        if (date != null) {
         LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
         return localDate.format(formatter);
        }else{
            return null;
        }
    }

    public static LocalDate formatStringToDate(String date){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(date, formatter);
    }

    public static Long getNumberOfDays(Date fromDate,Date toDate) {
        long timeInMillis = toDate.getTime() - fromDate.getTime();
        return timeInMillis/(1000 * 60 * 60 * 24);
    }

    public static Date getTodayDate() {
        LocalDate localDate = LocalDate.now();
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());    //localDate.atStartOfDay(ZoneId.systemDefault()) converts to ZonedDateTime object
    }

    public static LocalDate toLocalDate(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static String getTodayDateStr() {
        LocalDate localDate = LocalDate.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyy");
        return dateTimeFormatter.format(localDate);
    }
}
