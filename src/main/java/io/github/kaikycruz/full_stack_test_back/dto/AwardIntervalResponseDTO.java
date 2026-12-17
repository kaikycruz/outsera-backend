package io.github.kaikycruz.full_stack_test_back.dto;

import java.util.List;

public record AwardIntervalResponseDTO(
        List<ProducerIntervalDTO> min,
        List<ProducerIntervalDTO> max
) {
}
