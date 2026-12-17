package io.github.kaikycruz.full_stack_test_back.controller;

import io.github.kaikycruz.full_stack_test_back.dto.AwardIntervalResponseDTO;
import io.github.kaikycruz.full_stack_test_back.service.AwardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producers")
@RequiredArgsConstructor
public class AwardController {

    private final AwardService awardService;

    @GetMapping("/award-intervals")
    public ResponseEntity<AwardIntervalResponseDTO> getIntervals() {
        return ResponseEntity.ok(awardService.getIntervals());
    }
}
