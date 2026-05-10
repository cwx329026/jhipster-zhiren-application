package com.zhiren.daliuren.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class SolarTimeTestSamples {

    private static final Random random = new Random();
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static SolarTime getSolarTimeSample1() {
        return new SolarTime().seqNo(1).solarName("solarName1").solarTime("solarTime1").lunarTime("lunarTime1");
    }

    public static SolarTime getSolarTimeSample2() {
        return new SolarTime().seqNo(2).solarName("solarName2").solarTime("solarTime2").lunarTime("lunarTime2");
    }

    public static SolarTime getSolarTimeRandomSampleGenerator() {
        return new SolarTime()
            .seqNo(intCount.incrementAndGet())
            .solarName(UUID.randomUUID().toString())
            .solarTime(UUID.randomUUID().toString())
            .lunarTime(UUID.randomUUID().toString());
    }
}
