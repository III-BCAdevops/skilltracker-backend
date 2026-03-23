package com.skilltracker.service;

import com.skilltracker.dto.SkillDto;

import java.util.List;

public interface SkillService {

    SkillDto createSkill(SkillDto skillDto);

    List<SkillDto> getAllSkills();

    SkillDto getSkillById(Long id);

    SkillDto updateSkill(Long id, SkillDto skillDto);

    void deleteSkill(Long id);
}
