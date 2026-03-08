package org.example.adventures.repository;

import org.example.adventures.model.AdventureReview;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdventureReviewRepository extends CrudRepository<AdventureReview, Long> {
}
