package com.example.gym.controller;

import com.example.gym.model.MembershipPlan;
import com.example.gym.service.MembershipPlanService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class MembershipPlanController {

    private final MembershipPlanService membershipPlanService;

    public MembershipPlanController(MembershipPlanService membershipPlanService) {
        this.membershipPlanService = membershipPlanService;
    }

    @GetMapping
    public List<MembershipPlan> getAllPlans() {
        return membershipPlanService.findAll();
    }

    @GetMapping("/{id}")
    public MembershipPlan getById(@PathVariable Long id) {
        return membershipPlanService.findById(id);
    }
}
