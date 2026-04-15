package com.example.financeservice.service;

import com.example.financeservice.dto.request.PaymentMethodDTO;
import com.example.financeservice.model.PaymentMethod;
import com.example.financeservice.repository.PaymentMethodRepository;
import com.example.financeservice.utils.DtoConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentMethodService {

    private final PaymentMethodRepository paymentMethodRepository;
    private final DtoConverter dtoConverter;

    public List<PaymentMethodDTO> getAll() {
        return paymentMethodRepository.findAll().stream()
                .map(dtoConverter::toPaymentMethodDTO)
                .toList();
    }

    public PaymentMethodDTO getById(Long id) {
        return paymentMethodRepository.findById(id)
                .map(dtoConverter::toPaymentMethodDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nacin placanja nije pronadjen"));
    }

    public PaymentMethodDTO create(PaymentMethodDTO dto) {
        PaymentMethod method = new PaymentMethod();
        method.setMethodName(dto.getMethodName());
        method.setIsActive(dto.getIsActive());

        PaymentMethod saved = paymentMethodRepository.save(method);
        return dtoConverter.toPaymentMethodDTO(saved);
    }

    public PaymentMethodDTO update(Long id, PaymentMethodDTO dto) {
        PaymentMethod existing = paymentMethodRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nacin placanja nije pronadjen"));

        existing.setMethodName(dto.getMethodName());
        existing.setIsActive(dto.getIsActive());

        return dtoConverter.toPaymentMethodDTO(paymentMethodRepository.save(existing));
    }

    public void delete(Long id) {
        if (!paymentMethodRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nacin placanja nije pronadjen");
        }
        paymentMethodRepository.deleteById(id);
    }
}
