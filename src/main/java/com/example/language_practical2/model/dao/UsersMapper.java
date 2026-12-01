package com.example.language_practical2.model.dao;

import org.apache.ibatis.annotations.Mapper;

import com.example.language_practical2.model.dto.UsersDto;

@Mapper
public interface UsersMapper {
  UsersDto findByName(String name);
}