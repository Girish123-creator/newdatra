package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class CountryEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private Integer countryId;

public Integer getCountryId() {
	return countryId;
}

public void setCountryId(Integer countryId) {
	this.countryId = countryId;
}

public String getCountryname() {
	return countryname;
}

public void setCountryname(String countryname) {
	this.countryname = countryname;
}

private String countryname;

}
