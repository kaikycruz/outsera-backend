package io.github.kaikycruz.full_stack_test_back.service;

import io.github.kaikycruz.full_stack_test_back.database.model.Movie;
import io.github.kaikycruz.full_stack_test_back.database.repository.MovieRepository;
import io.github.kaikycruz.full_stack_test_back.dto.AwardIntervalResponseDTO;
import io.github.kaikycruz.full_stack_test_back.dto.ProducerIntervalDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AwardService {

    private final MovieRepository movieRepository;


    public AwardIntervalResponseDTO getIntervals() {
        List<Movie> winners = getWinners();
        List<ProducerIntervalDTO> intervals = calculateIntervals(groupYearsByProducer(winners));

        int min = intervals.stream().mapToInt(ProducerIntervalDTO::interval).min().orElse(0);
        int max = intervals.stream().mapToInt(ProducerIntervalDTO::interval).max().orElse(0);

        return new AwardIntervalResponseDTO(
                filterByInterval(intervals, min),
                filterByInterval(intervals, max)
        );
    }

    private List<Movie> getWinners() {
        return movieRepository.findByWinnerTrue();
    }

    private Map<String, List<Integer>> groupYearsByProducer(List<Movie> winners) {
        Map<String, List<Integer>> yearsByProducer = new HashMap<>();

        for (Movie movie : winners) {
            for (String producer : movie.getProducers().split("\\s*,\\s*(?:and\\s+)?|\\s+and\\s+")) {
                if (!producer.isBlank()) {
                    yearsByProducer.computeIfAbsent(producer.trim(), key -> new ArrayList<>())
                            .add(movie.getYear());
                }
            }
        }
        return yearsByProducer;
    }

    private List<ProducerIntervalDTO> calculateIntervals(Map<String, List<Integer>> yearsByProducer) {
        List<ProducerIntervalDTO> intervals = new ArrayList<>();

        yearsByProducer.forEach((producer, years) -> {
            Collections.sort(years);
            for (int i = 1; i < years.size(); i++) {
                int prev = years.get(i - 1);
                int following = years.get(i);
                intervals.add (new ProducerIntervalDTO(producer, following - prev, prev, following));
            }
        });
        return intervals;
    }

    private List<ProducerIntervalDTO> filterByInterval(List<ProducerIntervalDTO> intervals, int value) {
        return intervals.stream()
                .filter(item -> item.interval() == value)
                .toList();
    }

}
