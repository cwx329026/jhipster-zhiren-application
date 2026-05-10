package com.zhiren.daliuren.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A SolarTime.
 */
@Entity
@Table(name = "solar_time")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new", "id" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarTime implements Serializable, Persistable<String> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "seq_no")
    private Integer seqNo;

    @Id
    @Column(name = "solar_name")
    private String solarName;

    @Column(name = "solar_time")
    private String solarTime;

    @Column(name = "lunar_time")
    private String lunarTime;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    // jhipster-needle-entity-add-field - JHipster will add fields here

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

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @Override
    public String getId() {
        return this.solarName;
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public SolarTime setIsPersisted() {
        this.isPersisted = true;
        return this;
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
        return getSolarName() != null && getSolarName().equals(((SolarTime) o).getSolarName());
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
            "solarName=" + getSolarName() +
            ", seqNo=" + getSeqNo() +
            ", solarTime='" + getSolarTime() + "'" +
            ", lunarTime='" + getLunarTime() + "'" +
            "}";
    }
}
