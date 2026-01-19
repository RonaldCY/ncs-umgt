package org.hkp.streams2.base.util;

import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DateTimeUtil {

    /**
     *
     * @param localDateTime
     * @return String strDateFormat = "yyyy-MM-dd HH:mm:ss:SSSSSS";
     */
    public static String formatterDateTime(LocalDateTime localDateTime){
        if (localDateTime == null) return null;
        String strDateFormat = "yyyy-MM-dd HH:mm:ss:SSSSSS";
        DateTimeFormatter sdf = DateTimeFormatter.ofPattern(strDateFormat);
        return sdf.format(localDateTime);
    }
    public static String formatterDateTime(Date date){
        String strDateFormat = "yyyy-MM-dd HH:mm:ss";
        SimpleDateFormat sdf = new SimpleDateFormat(strDateFormat);
        return sdf.format(date);
    }
    /**
     *
     * @param localDateTime
     * @return String strDateFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSSSS";
     */
    public static String jsonFormatterDateTime(LocalDateTime localDateTime){
        if (localDateTime == null) return null;
        String strDateFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSSSS";
        DateTimeFormatter sdf = DateTimeFormatter.ofPattern(strDateFormat);
        return sdf.format(localDateTime);
    }

    /**
     *
     * @param dateStr
     * @return String strDateFormat = "yyyy-MM-dd";
     */
    public static Date formatterStringToDateYYYYMMDD(String dateStr){
        if (StringUtils.isBlank(dateStr)) return null;
        String strDateFormat = "yyyy-MM-dd";
        SimpleDateFormat sdf = new SimpleDateFormat(strDateFormat);
        Date date = null;
        try {
            date = sdf.parse(dateStr);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        return date;
    }

    /**
     *
     * @param dateStr with format "yyyy-MM-dd";
     * @return LocalDateTime
     */
    public static LocalDateTime formatterStringLocalDatetime(String dateStr){
        if (StringUtils.isBlank(dateStr)) return null;
        String strDateFormat = "yyyy-MM-dd";
        SimpleDateFormat sdf = new SimpleDateFormat(strDateFormat);
        Date date = null;
        try {
            date = sdf.parse(dateStr);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        return formatterDateToLocalDatetime(date);
    }

    public static LocalDateTime formatterDateToLocalDatetime(Date date){
        if (date == null) return null;
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }

    /**
     *
     * @param date
     * @return String strDateFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSSSS";
     */
    public static String formatterDateToString(Date date){
        LocalDateTime localDateTime = formatterDateToLocalDatetime(date);
        return jsonFormatterDateTime(localDateTime);
    }


    /**
     *
     * @param date String date
     * @param time String time
     * @return String strDateFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSSSS";
     */
    public static String combineStringToLocalDatetimeFormatter(String date, String time){
        if (StringUtils.isEmpty(date) && StringUtils.isEmpty(time)){
            return null;
        } else if (StringUtils.isEmpty(date)) {
            return Constant.LOCAL_DATE_TIME_SUPPLEMENT_DATE + time + Constant.LOCAL_DATE_TIME_SUPPLEMENT_SECOND;
        } else {
            return date + Constant.LOCAL_DATE_TIME_SUPPLEMENT_TIME;
        }
    }

    /**
     *
     * @param localDateTime
     * @return String strDateFormat = "yyyy-MM-dd";
     */
    public static String localDateTimeFormatterYYYYMMDD(LocalDateTime localDateTime){
        if (localDateTime == null) return null;
        String strDateFormat = "yyyy-MM-dd";
        DateTimeFormatter sdf = DateTimeFormatter.ofPattern(strDateFormat);
        return sdf.format(localDateTime);
    }
}
