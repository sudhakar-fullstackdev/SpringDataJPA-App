package com.example.repo;

import org.springframework.data.repository.CrudRepository;

import com.example.entity.UserInfoEntity;

public interface UserInfoRepository extends CrudRepository<UserInfoEntity, Integer> {



}
