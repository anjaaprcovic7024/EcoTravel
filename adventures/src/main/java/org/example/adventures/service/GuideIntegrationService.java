package org.example.adventures.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.adventures.client.GuidesClient;
import org.example.adventures.dto.GuideProfileDTO;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class GuideIntegrationService {

    private final GuidesClient guidesClient;

    @CircuitBreaker(name = "guidesService", fallbackMethod = "fallbackGetAllGuides")
    @Retry(name = "guidesService")
    public List<GuideProfileDTO> getAllGuides() {
        log.info("Pozivanje Guides servisa - getAllGuides");
        return guidesClient.getAllGuides();
    }

    @CircuitBreaker(name = "guidesService", fallbackMethod = "fallbackGetGuideById")
    @Retry(name = "guidesService")
    public GuideProfileDTO getGuideById(Long id) {
        log.info("Pozivanje Guides servisa - getGuideById: {}", id);
        GuideProfileDTO guide = guidesClient.getGuideById(id);
        validateGuideData(guide);
        return guide;
    }

    @CircuitBreaker(name = "guidesService", fallbackMethod = "fallbackFilterGuides")
    @Retry(name = "guidesService")
    public List<GuideProfileDTO> filterGuidesByRating(Double minRating) {
        log.info("Pozivanje Guides servisa - filter sa minRating: {}", minRating);
        List<GuideProfileDTO> guides = guidesClient.filterGuidesByRating(minRating);
        validateGuideList(guides, minRating);
        return guides;
    }

    @CircuitBreaker(name = "guidesService", fallbackMethod = "fallbackTopRatedGuides")
    @Retry(name = "guidesService")
    public List<GuideProfileDTO> getTopRatedGuides() {
        log.info("Pozivanje Guides servisa - getTopRatedGuides");
        List<GuideProfileDTO> guides = guidesClient.getTopRatedGuides();
        return guides;
    }

    @CircuitBreaker(name = "guidesService", fallbackMethod = "fallbackCertificationCount")
    @Retry(name = "guidesService")
    public Integer getCertificationCount(Long guideId) {
        log.info("Pozivanje Guides servisa - getCertificationCount za vodica: {}", guideId);
        Integer count = guidesClient.getCertificationCount(guideId);
        validateCertificationCount(count, guideId);
        return count;
    }

    private void validateGuideData(GuideProfileDTO guide) {
        if (guide == null) {
            throw new IllegalStateException("Guides servis vratio null objekat vodica");
        }
        if (guide.getRating() != null && (guide.getRating() < 0 || guide.getRating() > 5)) {
            throw new IllegalStateException("Guides servis vratio nevalidnu ocenu vodica: " + guide.getRating());
        }
        if (guide.getFirstName() == null || guide.getFirstName().isBlank()) {
            throw new IllegalStateException("Guides servis vratio vodica bez imena (ID: " + guide.getId() + ")");
        }
    }

    private void validateGuideList(List<GuideProfileDTO> guides, Double minRating) {
        if (guides == null) return;
        if (minRating != null) {
            boolean allMatch = guides.stream()
                    .allMatch(g -> g.getRating() != null && g.getRating() >= minRating);
            if (!allMatch) {
                log.warn("Guides servis vratio vodice koji ne zadovoljavaju minimalni uslov ocene: {}", minRating);
            }
        }
    }

    private void validateCertificationCount(Integer count, Long guideId) {
        if (count == null || count < 0) {
            throw new IllegalStateException("Nevalidan broj sertifikata za vodica ID: " + guideId);
        }
    }

    public List<GuideProfileDTO> fallbackGetAllGuides(Exception ex) {
        log.error("Fallback aktiviran za getAllGuides. Razlog: {}", ex.getMessage());
        return Collections.emptyList();
    }

    public GuideProfileDTO fallbackGetGuideById(Long id, Exception ex) {
        log.error("Fallback aktiviran za getGuideById({}). Razlog: {}", id, ex.getMessage());
        GuideProfileDTO fallback = new GuideProfileDTO();
        fallback.setId(id);
        fallback.setFirstName("Informacije o vodicu");
        fallback.setLastName("trenutno nedostupne");
        fallback.setRating(0.0);
        return fallback;
    }

    public List<GuideProfileDTO> fallbackFilterGuides(Double minRating, Exception ex) {
        log.error("Fallback aktiviran za filterGuidesByRating({}). Razlog: {}", minRating, ex.getMessage());
        return Collections.emptyList();
    }

    public List<GuideProfileDTO> fallbackTopRatedGuides(Exception ex) {
        log.error("Fallback aktiviran za getTopRatedGuides. Razlog: {}", ex.getMessage());
        return Collections.emptyList();
    }

    public Integer fallbackCertificationCount(Long guideId, Exception ex) {
        log.error("Fallback aktiviran za getCertificationCount({}). Razlog: {}", guideId, ex.getMessage());
        return -1;
    }
}