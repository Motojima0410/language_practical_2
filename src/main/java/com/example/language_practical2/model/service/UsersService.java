package com.example.language_practical2.model.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.language_practical2.model.dao.UsersDao;
import com.example.language_practical2.model.dto.UsersDto;

@Service
public class UsersService {

  @Autowired
  UsersDao usersDao;

  @Autowired
  PasswordEncoder passwordEncoder;

  public List<UsersDto> getUsers(String name) throws SQLException {
    return usersDao.getUsers(name);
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
    List<UsersDto> list = usersDao.getUsers(name);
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
    usersDao.registerUser(name, passwordEncoder.encode(password), role);
  }

  public int updateUser(int id, String name) throws SQLException {
    return usersDao.updateUser(id, name);
  }

  public int deleteUser(int id) throws SQLException {
    return usersDao.deleteUser(id);
  }
}
