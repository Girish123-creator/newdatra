package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CityEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer cityId;
private String cityName;

public Integer getCityId() {
	return cityId;
}

public void setCityId(Integer cityId) {
	this.cityId = cityId;
}

public String getCityName() {
	return cityName;
}

public void setCityName(String cityName) {
	this.cityName = cityName;
}

public StateEntity getState() {
	return state;
}

public void setState(StateEntity state) {
	this.state = state;
}

@ManyToOne()
@JoinColumn(name="state_id")
private StateEntity state;
}
