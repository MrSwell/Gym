package com.example.gym.service.impl;

import com.example.gym.exception.BadRequestException;
import com.example.gym.exception.ConflictException;
import com.example.gym.exception.ResourceNotFoundException;
import com.example.gym.model.User;
import com.example.gym.repository.MembershipPlanRepository;
import com.example.gym.repository.UserRepository;
import com.example.gym.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final MembershipPlanRepository membershipPlanRepository;

    public UserServiceImpl(UserRepository userRepository, MembershipPlanRepository membershipPlanRepository) {
        this.userRepository = userRepository;
        this.membershipPlanRepository = membershipPlanRepository;
    }

    @Override
    @Transactional
    public User create(User user) {
        if (user.getDocumentNumber() == null) {
            throw new BadRequestException("Document number is required");
        }
        if (userRepository.existsById(user.getDocumentNumber())) {
            throw new ConflictException(
                    "User with document number " + user.getDocumentNumber() + " already exists");
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public User findByDocumentNumber(Long documentNumber) {
        return userRepository.findById(documentNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User with document number " + documentNumber + " not found"));
    }

    @Override
    @Transactional
    public User update(Long documentNumber, User user) {
        User existing = findByDocumentNumber(documentNumber);
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setAge(user.getAge());
        if (user.getMembershipPlan() != null) {
            Long planId = user.getMembershipPlan().getId();
            if (planId == null) {
                throw new BadRequestException("Membership plan id is required when changing the plan");
            }
            existing.setMembershipPlan(membershipPlanRepository.findById(planId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Membership plan with id " + planId + " not found")));
        }
        return userRepository.save(existing);
    }

    @Override
    @Transactional
    public void delete(Long documentNumber) {
        User existing = findByDocumentNumber(documentNumber);
        userRepository.delete(existing);
    }
}
