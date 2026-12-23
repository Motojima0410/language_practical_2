package com.example.language_practical2.model.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.language_practical2.model.dao.SkillsMapper;
import com.example.language_practical2.model.dao.UsersMapper;
import com.example.language_practical2.model.dto.SkillsDto;
import com.example.language_practical2.model.dto.UsersDto;

@Service
public class SkillsService {

  @Autowired
  SkillsMapper skillsMapper;

  @Autowired
  UsersMapper usersMapper;

  public List<SkillsDto> getSkillsByUserId(int userId) {
    return skillsMapper.findByUserId(userId);
  }

  public List<String> getSkills(int userId) {
    return skillsMapper.findSkillNamesByUserId(userId);
  }

  public List<SkillsDto> getAllSkills(String skill, String sort) {
    String orderBy = "skills.id";
    if (sort != null && sort.equals("skill")) {
      orderBy = "skills.skill";
    }
    if (sort != null && sort.equals("name")) {
      orderBy = "users.name";
    }
    String keyword = (skill == null || skill.trim().equals("")) ? null : skill;
    return skillsMapper.findAll(keyword, orderBy);
  }

  public List<Map<String, Object>> getAllSkillsApi(String skill) {
    List<Map<String, Object>> list = new ArrayList<>();
    List<SkillsDto> skills = getAllSkills(skill, null);
    for (SkillsDto row : skills) {
      Map<String, Object> map = new HashMap<>();
      map.put("id", row.getId().intValue());
      map.put("skill", row.getSkill());
      map.put("name", row.getName());
      list.add(map);
    }
    return list;
  }

  public void addSkill(int userId, String skill) {
    checkCanEditUserSkills(userId);
    skillsMapper.insert(userId, skill);
  }

  public int updateSkill(int id, String skill) {
    checkCanEditSkill(id);
    return skillsMapper.update(id, skill);
  }

  public int deleteSkill(int id) {
    checkCanEditSkill(id);
    return skillsMapper.delete(id);
  }

  public boolean isAdmin() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication == null) {
      return false;
    }
    return authentication.getAuthorities().stream()
        .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
  }

  public Integer getCurrentUserId() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication == null) {
      return null;
    }
    UsersDto user = usersMapper.findByName(authentication.getName());
    if (user == null || user.getId() == null) {
      return null;
    }
    return user.getId().intValue();
  }

  private void checkCanEditUserSkills(int userId) {
    if (isAdmin()) {
      return;
    }
    Integer currentUserId = getCurrentUserId();
    if (currentUserId == null || currentUserId != userId) {
      throw new AccessDeniedException("自分のスキルのみ操作できます");
    }
  }

  private void checkCanEditSkill(int skillId) {
    if (isAdmin()) {
      return;
    }
    Integer ownerId = skillsMapper.findUserIdBySkillId(skillId);
    Integer currentUserId = getCurrentUserId();
    if (ownerId == null || currentUserId == null || !ownerId.equals(currentUserId)) {
      throw new AccessDeniedException("自分のスキルのみ操作できます");
    }
  }
}
