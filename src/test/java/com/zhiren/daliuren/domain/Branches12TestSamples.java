package com.zhiren.daliuren.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class Branches12TestSamples {

    private static final Random random = new Random();
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Branches12 getBranches12Sample1() {
        return new Branches12()
            .seqNo(1)
            .name("name1")
            .fiveElement("fiveElement1")
            .solarName("solarName1")
            .hiddenStems("hiddenStems1")
            .boneWeight(1);
    }

    public static Branches12 getBranches12Sample2() {
        return new Branches12()
            .seqNo(2)
            .name("name2")
            .fiveElement("fiveElement2")
            .solarName("solarName2")
            .hiddenStems("hiddenStems2")
            .boneWeight(2);
    }

    public static Branches12 getBranches12RandomSampleGenerator() {
        return new Branches12()
            .seqNo(intCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .fiveElement(UUID.randomUUID().toString())
            .solarName(UUID.randomUUID().toString())
            .hiddenStems(UUID.randomUUID().toString())
            .boneWeight(intCount.incrementAndGet());
    }
}
