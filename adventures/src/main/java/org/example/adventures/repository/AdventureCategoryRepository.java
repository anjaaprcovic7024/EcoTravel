package org.example.adventures.repository;

import org.example.adventures.model.AdventureCategory;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdventureCategoryRepository extends CrudRepository<AdventureCategory, Long> {
}
