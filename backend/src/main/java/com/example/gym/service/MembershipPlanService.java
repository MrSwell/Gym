package com.example.gym.service;

import com.example.gym.model.MembershipPlan;

import java.util.List;

public interface MembershipPlanService {

    List<MembershipPlan> findAll();

    MembershipPlan findById(Long id);
}
