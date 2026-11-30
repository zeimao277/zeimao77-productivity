package top.zeimao77.product.util;

import top.zeimao77.product.exception.BaseServiceRunException;
import top.zeimao77.product.exception.ExceptionCodeDefinition;
import top.zeimao77.product.model.ImmutablePair;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAccessor;

public class LocalDateTimeUtil {

    private LocalDateTimeUtil(){}

    public static final DateTimeFormatter STANDARDTIMESTAMPFORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    public static final DateTimeFormatter STANDARDDATETIMEFORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final DateTimeFormatter STANDARDDATEFORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final DateTimeFormatter NUMBERDATEFORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
    public static final DateTimeFormatter SMARTNUMBERDATEFORMATTER = DateTimeFormatter.ofPattern("yyMMdd");
    public static final DateTimeFormatter STANDARDTIMEFORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    public static final DateTimeFormatter UTCDATETIMEFORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX");
    public static final DateTimeFormatter ZONETIMESTAMPFORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");

    public static LocalDateTime parseDateTime(String text) {
        return LocalDateTime.parse(text, STANDARDDATETIMEFORMATTER);
    }

    public static LocalDateTime smartParse(String text) {
        DateTimeFormatter[] fs = new DateTimeFormatter[] {
                STANDARDDATETIMEFORMATTER,
                DateTimeFormatter.ISO_OFFSET_DATE_TIME,
                DateTimeFormatter.ISO_LOCAL_DATE_TIME,
                DateTimeFormatter.ISO_ZONED_DATE_TIME
        };
        for (DateTimeFormatter f : fs) {
            try {
                return LocalDateTime.parse(text,f);
            } catch (DateTimeParseException e) {}
        }
        throw new BaseServiceRunException(ExceptionCodeDefinition.WRONG_SOURCE,"parse date time faild, string:" + text);
    }

    public static LocalDate parseDate(String text) {
        return LocalDate.parse(text, STANDARDDATEFORMATTER);
    }

    public static LocalTime parseTime(String text) {
        return LocalTime.parse(text, STANDARDTIMEFORMATTER);
    }

    public static String toDateTime(TemporalAccessor dateTime) {
        return dateTime != null ? STANDARDDATETIMEFORMATTER.format(dateTime) : null;
    }

    public static String toDateTime(TemporalAccessor dateTime,DateTimeFormatter formatter) {
        return dateTime != null ? formatter.format(dateTime) : null;
    }

    public static String toDateTime(long dateTime, ZoneId zone) {
        return toDateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(dateTime), zone));
    }

    public static String toDate(TemporalAccessor dateTime) {
        return dateTime != null ? STANDARDDATEFORMATTER.format(dateTime) : null;
    }

    public static String toTime(TemporalAccessor dateTime) {
        return dateTime != null ? STANDARDTIMEFORMATTER.format(dateTime) : null;
    }

    public static String toDate(TemporalAccessor dateTime,DateTimeFormatter formatter) {
        return dateTime != null ? formatter.format(dateTime) : null;
    }

    public static String nowDateTime() {
        return toDateTime(LocalDateTime.now());
    }

    public static String nowDate() {
        return toDate(LocalDate.now());
    }

    public static long betweenSecond(LocalDateTime s,LocalDateTime e) {
        return ChronoUnit.SECONDS.between(s, e);
    }

    public static long monthDays(LocalDate month) {
        LocalDate s = LocalDate.of(month.getYear(),month.getMonth(),1);
        LocalDate e = s.plusMonths(1);
        return ChronoUnit.DAYS.between(s,e);
    }

    public static LocalDate yesterday() {
        return LocalDate.now().plusDays(-1);
    }

    public static LocalDate tomorrow() {
        return LocalDate.now().plusDays(1);
    }

    public static long toTimestamp(LocalDateTime localDateTime, ChronoUnit unit, ZoneId zoneId) {
        if (localDateTime == null || unit == null)
            throw new IllegalArgumentException("参数不能为null");
        if(zoneId == null)
            zoneId = ZoneId.systemDefault();
        Instant instant = localDateTime.atZone(zoneId).toInstant();
        return unit.between(Instant.EPOCH, instant);
    }

    public static ImmutablePair<LocalDateTime,LocalDateTime> rangeByMinutes(int before,int length) {
        LocalDateTime now = LocalDateTime.now().withSecond(0).withNano(0);
        LocalDateTime s = now.withSecond(0).plusMinutes(-1 * before);
        LocalDateTime e = s.plusMinutes(-1 * length);
        return new ImmutablePair<>(s,e);
    }

    public static ImmutablePair<LocalDateTime,LocalDateTime> rangeByHours(int before,int length) {
        LocalDateTime now = LocalDateTime.now().withSecond(0).withMinute(0).withNano(0);
        LocalDateTime s = now.withSecond(0).withMinute(0).plusHours(-1 * before);
        LocalDateTime e = s.plusHours(-1 * length);
        return new ImmutablePair<>(s,e);
    }

    public static ImmutablePair<LocalDate,LocalDate> rangeByDays(int before, int length) {
        LocalDate now = LocalDate.now();
        LocalDate s = now.plusDays(-1 * before);
        LocalDate e = s.plusDays(-1 * length);
        return new ImmutablePair<>(s,e);
    }


}
