package com.example.language_practical2.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.language_practical2.model.dto.SkillsDto;

@Mapper
public interface SkillsMapper {
  List<SkillsDto> findByUserId(int userId);

  List<String> findSkillNamesByUserId(int userId);

  List<SkillsDto> findAll(@Param("skill") String skill, @Param("orderBy") String orderBy);

  Integer findUserIdBySkillId(int id);

  void insert(@Param("userId") int userId, @Param("skill") String skill);

  int update(@Param("id") int id, @Param("skill") String skill);

  int delete(int id);
}
