package com.skilltracker.service;

import com.skilltracker.dto.SkillDto;
import com.skilltracker.entity.Skill;
import com.skilltracker.exception.ResourceNotFoundException;
import com.skilltracker.repository.SkillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillServiceImpl implements SkillService {

    private static final Logger LOGGER = LoggerFactory.getLogger(SkillServiceImpl.class);

    private final SkillRepository skillRepository;

    public SkillServiceImpl(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    public SkillDto createSkill(SkillDto skillDto) {
        Skill savedSkill = skillRepository.save(mapToEntity(skillDto));
        LOGGER.info("Created skill with id={} and name={}", savedSkill.getId(), savedSkill.getName());
        return mapToDto(savedSkill);
    }

    @Override
    public List<SkillDto> getAllSkills() {
        LOGGER.info("Fetching all skills");
        return skillRepository.findAll().stream().map(this::mapToDto).toList();
    }

    @Override
    public SkillDto getSkillById(Long id) {
        Skill skill = findSkillOrThrow(id);
        LOGGER.info("Fetched skill with id={}", id);
        return mapToDto(skill);
    }

    @Override
    public SkillDto updateSkill(Long id, SkillDto skillDto) {
        Skill existingSkill = findSkillOrThrow(id);
        existingSkill.setName(skillDto.getName());
        existingSkill.setLevel(skillDto.getLevel());
        existingSkill.setDescription(skillDto.getDescription());

        Skill updatedSkill = skillRepository.save(existingSkill);
        LOGGER.info("Updated skill with id={}", id);
        return mapToDto(updatedSkill);
    }

    @Override
    public void deleteSkill(Long id) {
        Skill existingSkill = findSkillOrThrow(id);
        skillRepository.delete(existingSkill);
        LOGGER.info("Deleted skill with id={}", id);
    }

    private Skill findSkillOrThrow(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + id));
    }

    // Keep DTO mapping in service to isolate API shape from persistence model.
    private SkillDto mapToDto(Skill skill) {
        return new SkillDto(skill.getId(), skill.getName(), skill.getLevel(), skill.getDescription());
    }

    private Skill mapToEntity(SkillDto skillDto) {
        return new Skill(skillDto.getId(), skillDto.getName(), skillDto.getLevel(), skillDto.getDescription());
    }
}
