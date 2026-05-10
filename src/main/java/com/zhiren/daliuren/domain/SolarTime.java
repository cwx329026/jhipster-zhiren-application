package com.zhiren.daliuren.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A SolarTime.
 */
@Entity
@Table(name = "solar_time")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarTime implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "seq_no")
    private Integer seqNo;

    @Column(name = "solar_name")
    private String solarName;

    @Column(name = "solar_time")
    private String solarTime;

    @Column(name = "lunar_time")
    private String lunarTime;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SolarTime id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSeqNo() {
        return this.seqNo;
    }

    public SolarTime seqNo(Integer seqNo) {
        this.setSeqNo(seqNo);
        return this;
    }

    public void setSeqNo(Integer seqNo) {
        this.seqNo = seqNo;
    }

    public String getSolarName() {
        return this.solarName;
    }

    public SolarTime solarName(String solarName) {
        this.setSolarName(solarName);
        return this;
    }

    public void setSolarName(String solarName) {
        this.solarName = solarName;
    }

    public String getSolarTime() {
        return this.solarTime;
    }

    public SolarTime solarTime(String solarTime) {
        this.setSolarTime(solarTime);
        return this;
    }

    public void setSolarTime(String solarTime) {
        this.solarTime = solarTime;
    }

    public String getLunarTime() {
        return this.lunarTime;
    }

    public SolarTime lunarTime(String lunarTime) {
        this.setLunarTime(lunarTime);
        return this;
    }

    public void setLunarTime(String lunarTime) {
        this.lunarTime = lunarTime;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarTime)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarTime) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarTime{" +
            "id=" + getId() +
            ", seqNo=" + getSeqNo() +
            ", solarName='" + getSolarName() + "'" +
            ", solarTime='" + getSolarTime() + "'" +
            ", lunarTime='" + getLunarTime() + "'" +
            "}";
    }
}
