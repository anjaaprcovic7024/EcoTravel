package com.ecotravel.accommodation.repository;

import com.ecotravel.accommodation.model.Unit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {

    // Filtriranje po tipu smjestaja
    List<Unit> findByUnitType(String unitType);

    // Filtriranje po gradu (kroz adresu)
    List<Unit> findByAddress_City(String city);

    // Filtriranje po cijeni - maksimalna cijena
    List<Unit> findByBasePricePerNightLessThanEqual(Double maxPrice);
}