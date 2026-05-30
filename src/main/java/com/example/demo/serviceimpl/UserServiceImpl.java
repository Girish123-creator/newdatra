package com.example.demo.serviceimpl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.spel.ast.NullLiteral;
import org.springframework.stereotype.Service;

import com.example.demo.EmailUtil.EmailUtils;
import com.example.demo.dto.CityDto;
import com.example.demo.dto.LoginDto;
import com.example.demo.dto.RegisterDto;
import com.example.demo.dto.ResetPwdDto;
import com.example.demo.dto.StateDto;
import com.example.demo.entity.CityEntity;
import com.example.demo.entity.CountryEntity;
import com.example.demo.entity.StateEntity;
import com.example.demo.entity.UserEntity;
import com.example.demo.repo.CityRepo;
import com.example.demo.repo.CountryRepo;
import com.example.demo.repo.StateRepo;
import com.example.demo.repo.UserRepo;
import com.example.demo.service.UserService;


@Service
public class UserServiceImpl implements UserService  {
@Autowired
public CountryRepo countryRepo;
@Autowired
public StateRepo stateRepo;
@Autowired
public CityRepo cityRepo;

@Autowired
public UserRepo userRepo;
@Autowired
private EmailUtils emailUtils;
	@Override
	public List<CountryEntity> getCountries() {
		  return countryRepo.findAll();
				
	}

	@Override
	public List<StateEntity>
	getState(Integer countryId) {

	    return stateRepo
	            .findByCountryEntityCountryId(
	                    countryId);
	}

	@Override
	public List<CityEntity> getCity(Integer stateId) {
		
		return cityRepo.findByStateStateId(stateId);
	}

	@Override
	public String registerUser(RegisterDto register) {
		UserEntity entity=new UserEntity();
	    entity.setName(register.getName());  
	    entity.setEmail(register.getEmail());
	    entity.setPhno(register.getPhno());
	    entity.setPwdUpdated("N");
	   CountryEntity country= countryRepo.findById(register.getCountryId()).get();
	   entity.setCountry(country);
	    StateEntity state = stateRepo.findById(register.getCityId()).get();
entity.setState(state);
  CityEntity city  =cityRepo.findById(register.getCityId()).get();
  entity.setCity(city);
  String tempPwd =
          UUID.randomUUID()
          .toString()
          .substring(0,6);

  entity.setPwd(tempPwd);
userRepo.save(entity);
emailUtils.sendEmail(register.getEmail(), tempPwd);
		return "registation completed";
	}

	@Override
	public String updatePwd(
	        ResetPwdDto resetPwdDto) {

	    UserEntity userEntity =
	            userRepo.findByEmailAndPwd(
	                    resetPwdDto.getEmail(),
	                    resetPwdDto.getOldPwd());

	    if(userEntity == null){

	        return "Invalid Old Password";
	    }

	    else {

	        if(resetPwdDto
	                .getConfirmPwd()
	                .equals(
	                 resetPwdDto.getNewPwd())) {

	            userEntity.setPwd(
	                    resetPwdDto.getNewPwd());

	            userEntity.setPwdUpdated("Y");

	            userRepo.save(userEntity);

	        }

	        else {

	            return "new password didnt match";
	        }
	    }

	    return "password changed successful";
	}

	@Override
	public String userLogin(LoginDto loginDto) {
		UserEntity userEntity= userRepo.findByEmailAndPwd(loginDto.getEmail(), loginDto.getPwd());
		if(userEntity==null) {
			  return "new password didnt match";
		}
		else {
			  return "Login successfull";
		}
		
	}

}
