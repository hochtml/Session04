package com.example.session04.repository;

import com.example.session04.model.entity.BorrowTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BorrowTicketRepository extends JpaRepository<BorrowTicket,Long> {
    // Tìm kiếm xem sách này có phiếu mượn nào đang ở trạng thái "BORROWED" không
    @Query("select count(bt.id) > 0 from BorrowTicket bt where bt.book.id = :bookId and bt.status = :status")
    boolean existsByBookIdAndStatus(@Param("bookId") long bookId, @Param("status") String status);
}