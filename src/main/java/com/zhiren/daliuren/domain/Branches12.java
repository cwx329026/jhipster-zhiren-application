package com.zhiren.daliuren.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A Branches12.
 */
@Entity
@Table(name = "branches12")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new", "id" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Branches12 implements Serializable, Persistable<String> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "seq_no")
    private Integer seqNo;

    @Id
    @Column(name = "name")
    private String name;

    @Column(name = "five_element")
    private String fiveElement;

    @Column(name = "solar_name")
    private String solarName;

    @Column(name = "hidden_stems")
    private String hiddenStems;

    @Column(name = "bone_weight")
    private Integer boneWeight;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Integer getSeqNo() {
        return this.seqNo;
    }

    public Branches12 seqNo(Integer seqNo) {
        this.setSeqNo(seqNo);
        return this;
    }

    public void setSeqNo(Integer seqNo) {
        this.seqNo = seqNo;
    }

    public String getName() {
        return this.name;
    }

    public Branches12 name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFiveElement() {
        return this.fiveElement;
    }

    public Branches12 fiveElement(String fiveElement) {
        this.setFiveElement(fiveElement);
        return this;
    }

    public void setFiveElement(String fiveElement) {
        this.fiveElement = fiveElement;
    }

    public String getSolarName() {
        return this.solarName;
    }

    public Branches12 solarName(String solarName) {
        this.setSolarName(solarName);
        return this;
    }

    public void setSolarName(String solarName) {
        this.solarName = solarName;
    }

    public String getHiddenStems() {
        return this.hiddenStems;
    }

    public Branches12 hiddenStems(String hiddenStems) {
        this.setHiddenStems(hiddenStems);
        return this;
    }

    public void setHiddenStems(String hiddenStems) {
        this.hiddenStems = hiddenStems;
    }

    public Integer getBoneWeight() {
        return this.boneWeight;
    }

    public Branches12 boneWeight(Integer boneWeight) {
        this.setBoneWeight(boneWeight);
        return this;
    }

    public void setBoneWeight(Integer boneWeight) {
        this.boneWeight = boneWeight;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @Override
    public String getId() {
        return this.name;
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public Branches12 setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Branches12)) {
            return false;
        }
        return getName() != null && getName().equals(((Branches12) o).getName());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Branches12{" +
            "name=" + getName() +
            ", seqNo=" + getSeqNo() +
            ", fiveElement='" + getFiveElement() + "'" +
            ", solarName='" + getSolarName() + "'" +
            ", hiddenStems='" + getHiddenStems() + "'" +
            ", boneWeight=" + getBoneWeight() +
            "}";
    }
}
