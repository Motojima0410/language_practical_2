package com.example.language_practical2.model.dto;

import java.math.BigDecimal;

public class UsersDto {
  private BigDecimal id;
  private String name;
  private String password;
  private Boolean enabled;
  private String role;

  public UsersDto() {
  }

  public UsersDto(BigDecimal id, String name) {
    this.id = id;
    this.name = name;
  }

  public void setId(BigDecimal id) {
    this.id = id;
  }

  public BigDecimal getId() {
    return id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getPassword() {
    return password;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public Boolean getEnabled() {
    return enabled;
  }

  public void setRole(String role) {
    this.role = role;
  }

  public String getRole() {
    return role;
  }
}