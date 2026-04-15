package com.example.bookingservice.service;

import com.example.bookingservice.dto.request.GuestDTO;
import com.example.bookingservice.model.Guest;
import com.example.bookingservice.model.GuestType;
import com.example.bookingservice.repository.GuestRepository;
import com.example.bookingservice.utils.DtoConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GuestService {

    private final GuestRepository guestRepository;
    private final DtoConverter dtoConverter;

    public List<GuestDTO> getAll() {
        return guestRepository.findAll().stream()
                .map(dtoConverter::toGuestDTO)
                .toList();
    }

    public GuestDTO getById(Long id) {
        return guestRepository.findById(id)
                .map(dtoConverter::toGuestDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Gost nije pronadjen"));
    }

    public GuestDTO create(GuestDTO dto) {
        if (guestRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Gost sa ovim emailom vec postoji");
        }

        validateCorporateGuest(dto);

        Guest guest = new Guest();
        guest.setFirstName(dto.getFirstName());
        guest.setLastName(dto.getLastName());
        guest.setEmail(dto.getEmail());
        guest.setPhoneNumber(dto.getPhoneNumber());
        guest.setGuestType(dto.getGuestType() != null ? dto.getGuestType() : GuestType.REGULAR);
        guest.setCompanyName(dto.getCompanyName());
        guest.setTaxId(dto.getTaxId());

        Guest saved = guestRepository.save(guest);
        return dtoConverter.toGuestDTO(saved);
    }

    public GuestDTO update(Long id, GuestDTO dto) {
        Guest existing = guestRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Gost nije pronadjen"));

        if (!existing.getEmail().equals(dto.getEmail()) && guestRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Gost sa ovim emailom vec postoji");
        }

        validateCorporateGuest(dto);

        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setEmail(dto.getEmail());
        existing.setPhoneNumber(dto.getPhoneNumber());
        existing.setGuestType(dto.getGuestType() != null ? dto.getGuestType() : GuestType.REGULAR);
        existing.setCompanyName(dto.getCompanyName());
        existing.setTaxId(dto.getTaxId());

        return dtoConverter.toGuestDTO(guestRepository.save(existing));
    }

    public void delete(Long id) {
        if (!guestRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Gost nije pronadjen");
        }
        guestRepository.deleteById(id);
    }

    private void validateCorporateGuest(GuestDTO dto) {
        if (dto.getGuestType() == GuestType.CORPORATE) {
            if (dto.getCompanyName() == null || dto.getCompanyName().isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Naziv firme je obavezan za CORPORATE goste");
            }
            if (dto.getTaxId() == null || dto.getTaxId().isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "PIB je obavezan za CORPORATE goste");
            }
        }
    }
}
