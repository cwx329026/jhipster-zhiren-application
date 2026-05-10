package com.zhiren.daliuren.domain;

import static com.zhiren.daliuren.domain.Stems10TestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.zhiren.daliuren.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class Stems10Test {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Stems10.class);
        Stems10 stems101 = getStems10Sample1();
        Stems10 stems102 = new Stems10();
        assertThat(stems101).isNotEqualTo(stems102);

        stems102.setId(stems101.getId());
        assertThat(stems101).isEqualTo(stems102);

        stems102 = getStems10Sample2();
        assertThat(stems101).isNotEqualTo(stems102);
    }
}
