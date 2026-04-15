package org.example.guides.repository;

import org.example.guides.model.GuideProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuideProfileRepository extends JpaRepository<GuideProfile, Long> {

    // JOIN sa certifications, filtrira vodice koji imaju aktivne sertifikate
    @Query("SELECT DISTINCT g FROM GuideProfile g JOIN g.certifications c WHERE c.expiryDate > CURRENT_DATE")
    List<GuideProfile> findGuidesWithActiveCertifications();

    // vodici sa ocenom iznad praga i odredjenim brojem sertifikata
    @Query("SELECT g FROM GuideProfile g WHERE g.rating >= :minRating AND SIZE(g.certifications) >= :minCerts")
    List<GuideProfile> findByRatingAndMinCertifications(
            @Param("minRating") Double minRating,
            @Param("minCerts") int minCerts);
}
