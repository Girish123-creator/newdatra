package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CityDto;
import com.example.demo.dto.LoginDto;
import com.example.demo.dto.RegisterDto;
import com.example.demo.dto.ResetPwdDto;
import com.example.demo.dto.StateDto;
import com.example.demo.entity.CityEntity;
import com.example.demo.entity.CountryEntity;
import com.example.demo.entity.StateEntity;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/userlogin")
@CrossOrigin("*")
public class UserController {
	@Autowired
	  private UserService service;
	
	@GetMapping("/countries")
	public List<CountryEntity>
	getCountries(){

	    return service.getCountries();
	}
	@GetMapping("/state/{countryId}")
	public List<StateEntity>  getState(@PathVariable Integer countryId) {
		 return service.getState(countryId);
	}
	
	@GetMapping("/city/{stateId}")
		public List<CityEntity> getCity(  @PathVariable Integer stateId){
		return service.getCity(stateId);
	
	}
	
	@PostMapping("/register")
	public String registerUser(@RequestBody RegisterDto register) {
		return service.registerUser(register);
	}
	@PostMapping("/update")
	public String updatePwd(@RequestBody ResetPwdDto resetPwdDto) {
		return service.updatePwd(resetPwdDto);
	}
	
	@PostMapping("/login")
	public String userLogin(@RequestBody LoginDto loginDto  ) {
		return service.userLogin(loginDto);
	}
}
