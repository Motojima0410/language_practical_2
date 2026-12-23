package com.example.language_practical2.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.language_practical2.model.dto.UsersDto;

@Mapper
public interface UsersMapper {
  UsersDto findByName(String name);

  List<UsersDto> getUsers(String name);

  void registerUser(@Param("name") String name, @Param("password") String password, @Param("role") String role);

  int updateUser(@Param("id") int id, @Param("name") String name);

  void deleteSkillsByUserId(int id);

  int deleteUser(int id);
}