package com.epam.lms.service;

import com.epam.lms.entity.LeaveRequest;
import com.epam.lms.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    private final LeaveRequestRepository repository;

    public LeaveService(LeaveRequestRepository repository) {
        this.repository = repository;
    }

    public LeaveRequest save(LeaveRequest leaveRequest) {
        leaveRequest.setStatus("PENDING");
        return repository.save(leaveRequest);
    }

    public List<LeaveRequest> getAllLeaves() {
        return repository.findAll();
    }

    public void updateStatus(Long id, String status) {

        LeaveRequest leave =
                repository.findById(id).orElseThrow();

        leave.setStatus(status);

        repository.save(leave);
    }

    public List<LeaveRequest> searchByEmployeeName(
            String employeeName) {

        return repository
                .findByEmployeeNameContainingIgnoreCase(
                        employeeName);
    }

    public long getTotalRequests() {
        return repository.count();
    }

    public long getApprovedRequests() {
        return repository.countByStatus("APPROVED");
    }

    public long getPendingRequests() {
        return repository.countByStatus("PENDING");
    }

    public long getRejectedRequests() {
        return repository.countByStatus("REJECTED");
    }

}
