package com.example.gym.unit;

import com.example.gym.exception.BadRequestException;
import com.example.gym.exception.ResourceNotFoundException;
import com.example.gym.model.MembershipPlan;
import com.example.gym.model.User;
import com.example.gym.repository.MembershipPlanRepository;
import com.example.gym.repository.UserRepository;
import com.example.gym.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private MembershipPlanRepository membershipPlanRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private final MembershipPlan plan = new MembershipPlan("DAY", new BigDecimal("7000"), true);

    @Test
    void createSavesUser() {
        User user = new User(1019288334L, "John Perez", "john@mail.com", 25, plan);
        when(userRepository.save(any(User.class))).thenReturn(user);

        User saved = userService.create(user);

        assertEquals("John Perez", saved.getName());
        assertEquals(1019288334L, saved.getDocumentNumber());
        verify(userRepository).save(user);
    }

    @Test
    void findByDocumentNumberThrowsWhenNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> userService.findByDocumentNumber(1L));
    }

    @Test
    void findByDocumentNumberReturnsUser() {
        User user = new User(   1019288334L, "John Perez", "john@mail.com", 25, plan);
        when(userRepository.findById(1019288334L)).thenReturn(Optional.of(user));

        User found = userService.findByDocumentNumber(1019288334L);

        assertEquals("john@mail.com", found.getEmail());
    }

    @Test
    void updateReplacesDetachedPlanWithManagedPlan() {
        MembershipPlan managedPlan = new MembershipPlan("MONTHLY", new BigDecimal("65000"), true);
        User existing = new User(1019288334L, "John Perez", "john@mail.com", 25, plan);
        MembershipPlan detachedPlan = new MembershipPlan();
        detachedPlan.setId(3L);
        User changes = new User(1019288334L, "John Perez", "john@mail.com", 26, detachedPlan);

        when(userRepository.findById(1019288334L)).thenReturn(Optional.of(existing));
        when(membershipPlanRepository.findById(3L)).thenReturn(Optional.of(managedPlan));
        when(userRepository.save(existing)).thenReturn(existing);

        User updated = userService.update(1019288334L, changes);

        assertEquals(managedPlan, updated.getMembershipPlan());
        assertEquals("MONTHLY", updated.getMembershipPlan().getName());
        assertEquals(new BigDecimal("65000"), updated.getMembershipPlan().getPrice());
    }

    @Test
    void updateThrowsWhenPlanIdIsNull() {
        User existing = new User(1019288334L, "John Perez", "john@mail.com", 25, plan);
        User changes = new User(1019288334L, "John Perez", "john@mail.com", 26, new MembershipPlan());

        when(userRepository.findById(1019288334L)).thenReturn(Optional.of(existing));

        assertThrows(BadRequestException.class, () -> userService.update(1019288334L, changes));
    }
}
