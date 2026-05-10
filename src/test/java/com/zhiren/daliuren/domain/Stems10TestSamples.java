package com.zhiren.daliuren.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class Stems10TestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Stems10 getStems10Sample1() {
        return new Stems10().id(1L).seqNo(1).name("name1").emolument("emolument1").lodging("lodging1").fiveElement("fiveElement1");
    }

    public static Stems10 getStems10Sample2() {
        return new Stems10().id(2L).seqNo(2).name("name2").emolument("emolument2").lodging("lodging2").fiveElement("fiveElement2");
    }

    public static Stems10 getStems10RandomSampleGenerator() {
        return new Stems10()
            .id(longCount.incrementAndGet())
            .seqNo(intCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .emolument(UUID.randomUUID().toString())
            .lodging(UUID.randomUUID().toString())
            .fiveElement(UUID.randomUUID().toString());
    }
}
