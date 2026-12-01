package com.example.language_practical2.model.dto;

import java.math.BigDecimal;

public class SkillsDto {
  private BigDecimal id;
  private BigDecimal userId;
  private String skill;
  private String name;

  public SkillsDto() {
  }

  public SkillsDto(BigDecimal id, String skill, String name) {
    this.id = id;
    this.skill = skill;
    this.name = name;
  }

  public SkillsDto(BigDecimal id, BigDecimal userId, String skill, String name) {
    this.id = id;
    this.userId = userId;
    this.skill = skill;
    this.name = name;
  }

  public void setId(BigDecimal id) {
    this.id = id;
  }

  public BigDecimal getId() {
    return id;
  }

  public void setUserId(BigDecimal userId) {
    this.userId = userId;
  }

  public BigDecimal getUserId() {
    return userId;
  }

  public void setSkill(String skill) {
    this.skill = skill;
  }

  public String getSkill() {
    return skill;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }
}
