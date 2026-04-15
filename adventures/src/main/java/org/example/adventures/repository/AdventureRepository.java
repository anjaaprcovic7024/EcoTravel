package org.example.adventures.repository;

import org.example.adventures.model.Adventure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdventureRepository extends JpaRepository<Adventure, Long> {

    // join kategorijom i filter po tezini i ceni
    @Query("SELECT a FROM Adventure a JOIN a.category c WHERE " +
            "(:difficulty IS NULL OR LOWER(a.difficultyLevel) = LOWER(:difficulty)) AND " +
            "(:maxPrice IS NULL OR a.basePrice <= :maxPrice)")
    List<Adventure> findByDifficultyAndMaxPrice(
            @Param("difficulty") String difficulty,
            @Param("maxPrice") Double maxPrice);

    // avanture sa prosecnom ocenom iznad praga
    @Query("SELECT a FROM Adventure a WHERE SIZE(a.reviews) > 0 AND " +
    "(SELECT AVG(r.rating) FROM AdventureReview r WHERE r.adventure = a) >= :minAvgRating")
    List<Adventure> findByMinAverageRating(@Param("minAvgRating") Double minAvgRating);

}
