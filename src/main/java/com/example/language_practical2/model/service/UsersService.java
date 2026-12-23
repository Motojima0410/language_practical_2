package com.example.language_practical2.model.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.language_practical2.model.dao.UsersMapper;
import com.example.language_practical2.model.dto.UsersDto;

@Service
public class UsersService {

  @Autowired
  UsersMapper usersMapper;

  @Autowired
  PasswordEncoder passwordEncoder;

  public List<UsersDto> getUsers(String name) throws SQLException {
    if (name == null || name.trim().equals("")) {
      return usersMapper.getUsers(null);
    }
    return usersMapper.getUsers(name);
  }

  public String getUserNameById(List<UsersDto> users, int userId) {
    for (UsersDto user : users) {
      if (user.getId().intValue() == userId) {
        return user.getName();
      }
    }
    return "";
  }

  public List<Map<String, Object>> getUsersApi(String name) throws SQLException {
    List<Map<String, Object>> users = new ArrayList<>();
    List<UsersDto> list = getUsers(name);
    for (UsersDto user : list) {
      Map<String, Object> map = new HashMap<>();
      map.put("id", user.getId().intValue());
      map.put("name", user.getName());
      users.add(map);
    }
    return users;
  }

  public void registerUser(String name, String password, String role) throws SQLException {
    if (role == null || (!role.equals("ADMIN") && !role.equals("USER"))) {
      role = "USER";
    }
    usersMapper.registerUser(name, passwordEncoder.encode(password), role);
  }

  public int updateUser(int id, String name) throws SQLException {
    return usersMapper.updateUser(id, name);
  }

  public int deleteUser(int id) throws SQLException {
    usersMapper.deleteSkillsByUserId(id);
    return usersMapper.deleteUser(id);
  }
}
