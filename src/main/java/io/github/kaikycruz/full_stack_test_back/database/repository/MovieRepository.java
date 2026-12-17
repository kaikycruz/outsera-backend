package io.github.kaikycruz.full_stack_test_back.database.repository;

import io.github.kaikycruz.full_stack_test_back.database.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    List<Movie> findByWinnerTrue();

}
