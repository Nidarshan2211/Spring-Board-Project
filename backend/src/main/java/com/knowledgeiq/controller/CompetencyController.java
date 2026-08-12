package com.knowledgeiq.controller;

import com.knowledgeiq.dto.SkillDto;
import com.knowledgeiq.service.CompetencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/competency")
public class CompetencyController {

    @Autowired
    private CompetencyService competencyService;

    @GetMapping("/framework/{roleId}")
    public ResponseEntity<List<SkillDto>> getFrameworkForRole(@PathVariable UUID roleId) {
        List<SkillDto> benchmarks = competencyService.getCompetencyFrameworkForRole(roleId);
        return ResponseEntity.ok(benchmarks);
    }
}
