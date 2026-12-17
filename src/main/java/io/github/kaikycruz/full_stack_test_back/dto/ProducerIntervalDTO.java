package io.github.kaikycruz.full_stack_test_back.dto;

public record ProducerIntervalDTO(
        String producer,
        Integer interval,
        Integer previousWin,
        Integer followingWin
) {
}
