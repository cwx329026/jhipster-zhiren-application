package com.zhiren.daliuren.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Stems10.
 */
@Entity
@Table(name = "stems10")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Stems10 implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "seq_no")
    private Integer seqNo;

    @Column(name = "name")
    private String name;

    @Column(name = "emolument")
    private String emolument;

    @Column(name = "lodging")
    private String lodging;

    @Column(name = "five_element")
    private String fiveElement;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Stems10 id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSeqNo() {
        return this.seqNo;
    }

    public Stems10 seqNo(Integer seqNo) {
        this.setSeqNo(seqNo);
        return this;
    }

    public void setSeqNo(Integer seqNo) {
        this.seqNo = seqNo;
    }

    public String getName() {
        return this.name;
    }

    public Stems10 name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmolument() {
        return this.emolument;
    }

    public Stems10 emolument(String emolument) {
        this.setEmolument(emolument);
        return this;
    }

    public void setEmolument(String emolument) {
        this.emolument = emolument;
    }

    public String getLodging() {
        return this.lodging;
    }

    public Stems10 lodging(String lodging) {
        this.setLodging(lodging);
        return this;
    }

    public void setLodging(String lodging) {
        this.lodging = lodging;
    }

    public String getFiveElement() {
        return this.fiveElement;
    }

    public Stems10 fiveElement(String fiveElement) {
        this.setFiveElement(fiveElement);
        return this;
    }

    public void setFiveElement(String fiveElement) {
        this.fiveElement = fiveElement;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Stems10)) {
            return false;
        }
        return getId() != null && getId().equals(((Stems10) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Stems10{" +
            "id=" + getId() +
            ", seqNo=" + getSeqNo() +
            ", name='" + getName() + "'" +
            ", emolument='" + getEmolument() + "'" +
            ", lodging='" + getLodging() + "'" +
            ", fiveElement='" + getFiveElement() + "'" +
            "}";
    }
}
