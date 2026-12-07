package com.epam.lms.repository;

import com.epam.lms.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LeaveRequestRepository
        extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployeeNameContainingIgnoreCase(
            String employeeName);
    long countByStatus(String status);
}