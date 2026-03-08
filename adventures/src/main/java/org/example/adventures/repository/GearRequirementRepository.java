package org.example.adventures.repository;

import org.example.adventures.model.GearRequirement;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GearRequirementRepository extends CrudRepository<GearRequirement, Long> {
}
