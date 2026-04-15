package com.example.bookingservice.service;

import com.example.bookingservice.dto.request.AddOnItemRequestDTO;
import com.example.bookingservice.dto.response.AddOnItemDTO;
import com.example.bookingservice.model.AddOnItem;
import com.example.bookingservice.model.Booking;
import com.example.bookingservice.repository.AddOnItemRepository;
import com.example.bookingservice.repository.BookingRepository;
import com.example.bookingservice.utils.DtoConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddOnItemService {

    private final AddOnItemRepository addOnItemRepository;
    private final BookingRepository bookingRepository;
    private final DtoConverter dtoConverter;

    public List<AddOnItemDTO> getAll() {
        return addOnItemRepository.findAll().stream()
                .map(dtoConverter::toAddOnItemDTO)
                .toList();
    }

    public AddOnItemDTO getById(Long id) {
        return addOnItemRepository.findById(id)
                .map(dtoConverter::toAddOnItemDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dodatna usluga nije pronadjena"));
    }

    public List<AddOnItemDTO> getByBookingId(Long bookingId) {
        if (!bookingRepository.existsById(bookingId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena");
        }
        return addOnItemRepository.findByBookingId(bookingId).stream()
                .map(dtoConverter::toAddOnItemDTO)
                .toList();
    }

    @Transactional
    public AddOnItemDTO create(AddOnItemRequestDTO dto) {
        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena"));

        AddOnItem item = new AddOnItem();
        item.setBooking(booking);
        item.setServiceName(dto.getServiceName());
        item.setPrice(dto.getPrice());

        return dtoConverter.toAddOnItemDTO(addOnItemRepository.save(item));
    }

    @Transactional
    public AddOnItemDTO update(Long id, AddOnItemRequestDTO dto) {
        AddOnItem existing = addOnItemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dodatna usluga nije pronadjena"));

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rezervacija nije pronadjena"));

        existing.setBooking(booking);
        existing.setServiceName(dto.getServiceName());
        existing.setPrice(dto.getPrice());

        return dtoConverter.toAddOnItemDTO(addOnItemRepository.save(existing));
    }

    @Transactional
    public void delete(Long id) {
        if (!addOnItemRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Dodatna usluga nije pronadjena");
        }
        addOnItemRepository.deleteById(id);
    }
}
