package com.zhiren.daliuren.domain;

import static com.zhiren.daliuren.domain.Branches12TestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.zhiren.daliuren.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class Branches12Test {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Branches12.class);
        Branches12 branches121 = getBranches12Sample1();
        Branches12 branches122 = new Branches12();
        assertThat(branches121).isNotEqualTo(branches122);

        branches122.setName(branches121.getName());
        assertThat(branches121).isEqualTo(branches122);

        branches122 = getBranches12Sample2();
        assertThat(branches121).isNotEqualTo(branches122);
    }
}
