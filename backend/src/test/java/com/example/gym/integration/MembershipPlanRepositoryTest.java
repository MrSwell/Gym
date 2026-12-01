package com.example.gym.integration;

import com.example.gym.model.MembershipPlan;
import com.example.gym.repository.MembershipPlanRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// =====================================================================
// TEST DE INTEGRACIÓN del repositorio: @DataJpaTest levanta una base de
// datos H2 en memoria real (no mocks) y prueba que las consultas JPA
// funcionan contra SQL verdadero (tablas, FK, unique...).
// spring.sql.init.mode=never evita que se ejecute data.sql: aquí los
// datos los crea cada prueba y al terminar se hace rollback.
// =====================================================================
@DataJpaTest(properties = "spring.sql.init.mode=never")
class MembershipPlanRepositoryTest {

    @Autowired
    private MembershipPlanRepository membershipPlanRepository;

    @Test
    void savesAndFindsPlanByName() {
        MembershipPlan plan = membershipPlanRepository.save(
                new MembershipPlan("DAY", new BigDecimal("7000"), true));

        Optional<MembershipPlan> found = membershipPlanRepository.findByName("DAY");

        assertTrue(found.isPresent());
        assertEquals(new BigDecimal("7000"), found.get().getPrice());
        assertTrue(found.get().getActive());
        assertEquals(plan.getId(), found.get().getId());
    }

    @Test
    void returnsEmptyWhenPlanNameDoesNotExist() {
        assertTrue(membershipPlanRepository.findByName("WEEKLY").isEmpty());
    }
}
