package com.ex.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.Column;

@Entity
@Table(name = "passport")
public class Passport {

    @Id
    private int passportId;

    @Column(name = "passport_validity")
    private String passportValidity;

    public Passport() {
        super();
    }

    public Passport(int passportId, String passportValidity) {
        super();
        this.passportId = passportId;
        this.passportValidity = passportValidity;
    }

    public int getPassportId() {
        return passportId;
    }

    public void setPassportId(int passportId) {
        this.passportId = passportId;
    }

    public String getPassportValidity() {
        return passportValidity;
    }

    public void setPassportValidity(String passportValidity) {
        this.passportValidity = passportValidity;
    }

    @Override
    public String toString() {
        return "Passport [passportId=" + passportId + ", passportValidity=" + passportValidity + "]";
    }
}
