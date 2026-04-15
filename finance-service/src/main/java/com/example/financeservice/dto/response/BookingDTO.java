package com.example.financeservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingDTO {
    private Long id;
    private Long unitId;
    private String unitType;
    private GuestInfoDTO guest;
    private CancellationPolicyInfoDTO cancellationPolicy;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalPrice;
    private String status;
    private List<AddOnItemInfoDTO> addOnItems;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class GuestInfoDTO {
        private Long id;
        private String firstName;
        private String lastName;
        private String email;
        private String phoneNumber;
        private String guestType;
        private String companyName;
        private String taxId;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CancellationPolicyInfoDTO {
        private Long id;
        private String policyName;
        private BigDecimal refundPercentage;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AddOnItemInfoDTO {
        private Long id;
        private Long bookingId;
        private String serviceName;
        private BigDecimal price;
    }
}
