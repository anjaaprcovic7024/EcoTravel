package com.example.financeservice.service;

import com.example.financeservice.dto.request.TaxRateRequestDTO;
import com.example.financeservice.dto.response.TaxRateDTO;
import com.example.financeservice.model.TaxRate;
import com.example.financeservice.repository.TaxRateRepository;
import com.example.financeservice.utils.DtoConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaxRateService {

    private final TaxRateRepository taxRateRepository;
    private final DtoConverter dtoConverter;

    public List<TaxRateDTO> getAll() {
        return taxRateRepository.findAll().stream()
                .map(dtoConverter::toTaxRateDTO)
                .toList();
    }

    public TaxRateDTO getById(Long id) {
        return taxRateRepository.findById(id)
                .map(dtoConverter::toTaxRateDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Poreska stopa nije pronadjena"));
    }

    public TaxRateDTO create(TaxRateRequestDTO dto) {
        TaxRate taxRate = new TaxRate();
        taxRate.setTaxName(dto.getTaxName());
        taxRate.setPercentage(dto.getPercentage());

        TaxRate saved = taxRateRepository.save(taxRate);
        return dtoConverter.toTaxRateDTO(saved);
    }

    public TaxRateDTO update(Long id, TaxRateRequestDTO dto) {
        TaxRate existing = taxRateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Poreska stopa nije pronadjena"));

        existing.setTaxName(dto.getTaxName());
        existing.setPercentage(dto.getPercentage());

        return dtoConverter.toTaxRateDTO(taxRateRepository.save(existing));
    }

    public void delete(Long id) {
        if (!taxRateRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Poreska stopa nije pronadjena");
        }
        taxRateRepository.deleteById(id);
    }
}
