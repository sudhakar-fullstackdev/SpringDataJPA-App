package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.UserInfoEntity;
import com.example.repo.UserInfoRepository;

@Service
public class UserInfoService {

	@Autowired
	private UserInfoRepository repo;


	public void saveUserInfo() {
        UserInfoEntity user = new UserInfoEntity();

        user.setId(100) ;
        user.setName("Sudhakar");
        user.setAge(30);
        user.setCity("Singapore");

        repo.save(user);

	}
}
