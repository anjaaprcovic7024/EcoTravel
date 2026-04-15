package org.example.adventures.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.example.adventures.dto.GuideProfileDTO;
import org.example.adventures.dto.GuideCertificationDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "guides-service", url = "http://localhost:8087")
public interface GuidesClient {

    @GetMapping("/api/guides")
    List<GuideProfileDTO> getAllGuides();

    @GetMapping("/api/guides/{id}")
    GuideProfileDTO getGuideById(@PathVariable("id") Long id);

    @GetMapping("/api/guides/filter")
    List<GuideProfileDTO> filterGuidesByRating(@RequestParam(required = false) Double minRating);

    @GetMapping("/api/guides/top-rated")
    List<GuideProfileDTO> getTopRatedGuides();

    @GetMapping("/api/guides/{id}/certification-count")
    Integer getCertificationCount(@PathVariable("id") Long id);
}