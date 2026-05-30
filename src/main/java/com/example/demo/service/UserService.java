package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.RegisterDto;
import com.example.demo.dto.ResetPwdDto;
import com.example.demo.entity.CityEntity;
import com.example.demo.entity.CountryEntity;
import com.example.demo.entity.StateEntity;

public interface UserService {

	public List<CountryEntity> getCountries();

	public List<StateEntity> getState(Integer countryId);

	public List<CityEntity> getCity(Integer stateId) ;

	public String registerUser(RegisterDto register);

	public String updatePwd(ResetPwdDto resetPwdDto);

	public String userLogin(LoginDto loginDto);
}
