package io.github.kaikycruz.full_stack_test_back.utils;

import io.github.kaikycruz.full_stack_test_back.database.model.Movie;
import io.github.kaikycruz.full_stack_test_back.database.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CsvLoader implements ApplicationRunner {

    private final MovieRepository movieRepository;

    @Value("${Movielist.csv:classpath:Movielist.csv}")
    private Resource file;

    @Override
    public void run(ApplicationArguments args) throws IOException {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDelimiter(';')
                .setHeader()
                .setSkipHeaderRecord(true)
                .setTrim(true)
                .get();

        try (Reader reader = new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8); CSVParser parser = format.parse(reader)) {
            List<Movie> movies = parser.stream()
                    .map(this::toMovie)
                    .toList();

            movieRepository.saveAll(movies);
        }

    }

    private Movie toMovie(CSVRecord record) {
        Movie movie = new Movie();
        movie.setYear(Integer.valueOf(record.get("year")));
        movie.setTitle(record.get("title"));
        movie.setStudios(record.get("studios"));
        movie.setProducers(record.get("producers"));
        movie.setWinner(record.isSet("winner") && "yes".equalsIgnoreCase(record.get("winner")));
        return movie;
    }
}
