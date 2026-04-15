package com.example.bookingservice.utils;

import com.example.bookingservice.dto.request.GuestDTO;
import com.example.bookingservice.dto.response.AddOnItemDTO;
import com.example.bookingservice.dto.response.BookingResponseDTO;
import com.example.bookingservice.dto.response.BookingStatusLogDTO;
import com.example.bookingservice.dto.response.CancellationPolicyDTO;
import com.example.bookingservice.model.*;
import org.springframework.stereotype.Component;

@Component
public class DtoConverter {

    public GuestDTO toGuestDTO(Guest guest) {
        GuestDTO dto = new GuestDTO();
        dto.setId(guest.getId());
        dto.setFirstName(guest.getFirstName());
        dto.setLastName(guest.getLastName());
        dto.setEmail(guest.getEmail());
        dto.setPhoneNumber(guest.getPhoneNumber());
        dto.setGuestType(guest.getGuestType());
        dto.setCompanyName(guest.getCompanyName());
        dto.setTaxId(guest.getTaxId());
        return dto;
    }

    public CancellationPolicyDTO toCancellationPolicyDTO(CancellationPolicy policy) {
        CancellationPolicyDTO dto = new CancellationPolicyDTO();
        dto.setId(policy.getId());
        dto.setPolicyName(policy.getPolicyName());
        dto.setRefundPercentage(policy.getRefundPercentage());
        return dto;
    }

    public AddOnItemDTO toAddOnItemDTO(AddOnItem item) {
        AddOnItemDTO dto = new AddOnItemDTO();
        dto.setId(item.getId());
        dto.setBookingId(item.getBooking().getId());
        dto.setServiceName(item.getServiceName());
        dto.setPrice(item.getPrice());
        return dto;
    }

    public BookingStatusLogDTO toBookingStatusLogDTO(BookingStatusLog log) {
        BookingStatusLogDTO dto = new BookingStatusLogDTO();
        dto.setId(log.getId());
        dto.setBookingId(log.getBooking().getId());
        dto.setOldStatus(log.getOldStatus());
        dto.setNewStatus(log.getNewStatus());
        dto.setChangedAt(log.getChangedAt());
        return dto;
    }

    public BookingResponseDTO toBookingResponseDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.setId(booking.getId());
        dto.setUnitId(booking.getUnitId());
        dto.setUnitType(booking.getUnitType());
        dto.setStartDate(booking.getStartDate());
        dto.setEndDate(booking.getEndDate());
        dto.setTotalPrice(booking.getTotalPrice());
        dto.setStatus(booking.getStatus());

        dto.setGuest(toGuestDTO(booking.getGuest()));
        dto.setCancellationPolicy(toCancellationPolicyDTO(booking.getCancellationPolicy()));

        if (booking.getAddOnItems() != null) {
            dto.setAddOnItems(booking.getAddOnItems().stream()
                    .map(this::toAddOnItemDTO)
                    .toList());
        }

        return dto;
    }
}
