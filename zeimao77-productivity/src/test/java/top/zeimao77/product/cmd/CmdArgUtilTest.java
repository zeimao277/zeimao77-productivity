package top.zeimao77.product.cmd;

import org.junit.jupiter.api.Test;
import top.zeimao77.product.main.BaseMain;
import top.zeimao77.product.util.LocalDateTimeUtil;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

class CmdArgUtilTest extends BaseMain {


    @Test
    void findOpt() {
        long timestamp = LocalDateTimeUtil.toTimestamp(LocalDateTime.now(), ChronoUnit.SECONDS, null);
        System.out.println(timestamp);
        timestamp = LocalDateTimeUtil.toTimestamp(LocalDateTime.now(), ChronoUnit.MILLIS, null);
        System.out.println(timestamp);
        timestamp = LocalDateTimeUtil.toTimestamp(LocalDateTime.now(), ChronoUnit.MICROS, null);
        System.out.println(timestamp);
        timestamp = LocalDateTimeUtil.toTimestamp(LocalDateTime.now(), ChronoUnit.NANOS, null);
        System.out.println(timestamp);
    }
}