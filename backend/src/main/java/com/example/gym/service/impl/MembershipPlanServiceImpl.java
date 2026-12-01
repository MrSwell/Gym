package com.example.gym.service.impl;

import com.example.gym.exception.ResourceNotFoundException;
import com.example.gym.model.MembershipPlan;
import com.example.gym.repository.MembershipPlanRepository;
import com.example.gym.service.MembershipPlanService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MembershipPlanServiceImpl implements MembershipPlanService {

    private final MembershipPlanRepository membershipPlanRepository;

    public MembershipPlanServiceImpl(MembershipPlanRepository membershipPlanRepository) {
        this.membershipPlanRepository = membershipPlanRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MembershipPlan> findAll() {
        return membershipPlanRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public MembershipPlan findById(Long id) {
        return membershipPlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership plan with id " + id + " not found"));
    }
}
