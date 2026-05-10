package com.zhiren.daliuren.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class SolarTimeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static SolarTime getSolarTimeSample1() {
        return new SolarTime().id(1L).seqNo(1).solarName("solarName1").solarTime("solarTime1").lunarTime("lunarTime1");
    }

    public static SolarTime getSolarTimeSample2() {
        return new SolarTime().id(2L).seqNo(2).solarName("solarName2").solarTime("solarTime2").lunarTime("lunarTime2");
    }

    public static SolarTime getSolarTimeRandomSampleGenerator() {
        return new SolarTime()
            .id(longCount.incrementAndGet())
            .seqNo(intCount.incrementAndGet())
            .solarName(UUID.randomUUID().toString())
            .solarTime(UUID.randomUUID().toString())
            .lunarTime(UUID.randomUUID().toString());
    }
}
