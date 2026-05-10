package com.zhiren.daliuren.domain;

import static com.zhiren.daliuren.domain.SolarTimeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.zhiren.daliuren.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SolarTimeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SolarTime.class);
        SolarTime solarTime1 = getSolarTimeSample1();
        SolarTime solarTime2 = new SolarTime();
        assertThat(solarTime1).isNotEqualTo(solarTime2);

        solarTime2.setSolarName(solarTime1.getSolarName());
        assertThat(solarTime1).isEqualTo(solarTime2);

        solarTime2 = getSolarTimeSample2();
        assertThat(solarTime1).isNotEqualTo(solarTime2);
    }
}
