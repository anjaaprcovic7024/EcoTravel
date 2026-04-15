package com.example.financeservice.repository;

import com.example.financeservice.model.Invoice;
import com.example.financeservice.model.InvoiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findByBookingId(Long bookingId);

    List<Invoice> findByBookingIdIn(List<Long> bookingIds);

    @Query("SELECT i FROM Invoice i WHERE " +
           "(:status IS NULL OR i.status = :status) AND " +
           "(:bookingId IS NULL OR i.bookingId = :bookingId) AND " +
           "(:fromDate IS NULL OR i.createdAt >= :fromDate) AND " +
           "(:toDate IS NULL OR i.createdAt <= :toDate)")
    List<Invoice> findByFilters(
            @Param("status") InvoiceStatus status,
            @Param("bookingId") Long bookingId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query("SELECT i FROM Invoice i JOIN FETCH i.taxRate t WHERE t.taxName = :taxName")
    List<Invoice> findInvoicesByTaxRateName(@Param("taxName") String taxName);

    @Query("SELECT i.status, SUM(i.totalAmount), COUNT(i) FROM Invoice i GROUP BY i.status")
    List<Object[]> getInvoiceStatisticsByStatus();
}
