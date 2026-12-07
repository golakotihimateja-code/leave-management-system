package com.epam.lms.controller;

import com.epam.lms.entity.LeaveRequest;
import com.epam.lms.service.LeaveService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @GetMapping("/leave")
    public String leavePage(Model model) {

        model.addAttribute(
                "leaveRequest",
                new LeaveRequest());

        model.addAttribute(
                "leaves",
                leaveService.getAllLeaves());

        model.addAttribute(
                "totalCount",
                leaveService.getTotalRequests());

        model.addAttribute(
                "approvedCount",
                leaveService.getApprovedRequests());

        model.addAttribute(
                "pendingCount",
                leaveService.getPendingRequests());

        model.addAttribute(
                "rejectedCount",
                leaveService.getRejectedRequests());

        return "leave";
    }

    @PostMapping("/apply")
    public String applyLeave(
            @ModelAttribute LeaveRequest leaveRequest) {

        leaveService.save(leaveRequest);

        return "redirect:/leave";
    }

    @GetMapping("/approve/{id}")
    public String approveLeave(@PathVariable Long id) {

        leaveService.updateStatus(id, "APPROVED");

        return "redirect:/leave";
    }

    @GetMapping("/reject/{id}")
    public String rejectLeave(@PathVariable Long id) {

        leaveService.updateStatus(id, "REJECTED");

        return "redirect:/leave";
    }

    @GetMapping("/search")
    public String searchLeave(
            @RequestParam String employeeName,
            Model model) {

        model.addAttribute(
                "leaveRequest",
                new LeaveRequest());

        model.addAttribute(
                "leaves",
                leaveService.searchByEmployeeName(
                        employeeName));

        model.addAttribute(
                "totalCount",
                leaveService.getTotalRequests());

        model.addAttribute(
                "approvedCount",
                leaveService.getApprovedRequests());

        model.addAttribute(
                "pendingCount",
                leaveService.getPendingRequests());

        model.addAttribute(
                "rejectedCount",
                leaveService.getRejectedRequests());

        return "leave";
    }
}
