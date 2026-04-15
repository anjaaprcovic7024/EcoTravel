package com.example.bookingservice.service;

import com.example.bookingservice.dto.request.CancellationPolicyRequestDTO;
import com.example.bookingservice.dto.response.CancellationPolicyDTO;
import com.example.bookingservice.model.CancellationPolicy;
import com.example.bookingservice.repository.CancellationPolicyRepository;
import com.example.bookingservice.utils.DtoConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CancellationPolicyService {

    private final CancellationPolicyRepository policyRepository;
    private final DtoConverter dtoConverter;

    public List<CancellationPolicyDTO> getAll() {
        return policyRepository.findAll().stream()
                .map(dtoConverter::toCancellationPolicyDTO)
                .toList();
    }

    public CancellationPolicyDTO getById(Long id) {
        return policyRepository.findById(id)
                .map(dtoConverter::toCancellationPolicyDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Politika otkazivanja nije pronadjena"));
    }

    public CancellationPolicyDTO create(CancellationPolicyRequestDTO dto) {
        CancellationPolicy policy = new CancellationPolicy();
        policy.setPolicyName(dto.getPolicyName());
        policy.setRefundPercentage(dto.getRefundPercentage());

        CancellationPolicy saved = policyRepository.save(policy);
        return dtoConverter.toCancellationPolicyDTO(saved);
    }

    public CancellationPolicyDTO update(Long id, CancellationPolicyRequestDTO dto) {
        CancellationPolicy existing = policyRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Politika otkazivanja nije pronadjena"));
        existing.setPolicyName(dto.getPolicyName());
        existing.setRefundPercentage(dto.getRefundPercentage());
        return dtoConverter.toCancellationPolicyDTO(policyRepository.save(existing));
    }

    public void delete(Long id) {
        if (!policyRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Politika otkazivanja nije pronadjena");
        }
        policyRepository.deleteById(id);
    }
}
