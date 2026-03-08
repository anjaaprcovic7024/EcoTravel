package org.example.adventures.repository;

import org.example.adventures.model.Adventure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdventureRepository extends CrudRepository<Adventure, Long>{
}
