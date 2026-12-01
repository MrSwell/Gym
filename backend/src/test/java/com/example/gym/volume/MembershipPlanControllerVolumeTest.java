package com.example.gym.volume;

import com.example.gym.controller.MembershipPlanController;
import com.example.gym.model.MembershipPlan;
import com.example.gym.service.MembershipPlanService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class MembershipPlanControllerVolumeTest {

    @InjectMocks
    private MembershipPlanController membershipPlanController;

    @Mock
    private MembershipPlanService membershipPlanService;

    private MembershipPlan crearPlan(Long id, String name, String price, boolean active) {
        MembershipPlan plan = new MembershipPlan(name, new BigDecimal(price), active);
        plan.setId(id);
        return plan;
    }

    @Test
    public void pruebaVolumenListarMilPlanes() {
        List<MembershipPlan> planes = new ArrayList<>();
        for (long i = 1; i <= 1000; i++) {
            planes.add(crearPlan(i, "PLAN" + i, String.valueOf(1000 * i), i % 2 == 0));
        }
        when(membershipPlanService.findAll()).thenReturn(planes);

        List<MembershipPlan> resultado = membershipPlanController.getAllPlans();

        assertEquals(1000, resultado.size());
        // El último plan conserva id y precio (los datos viajan intactos).
        assertEquals(1000L, resultado.get(999).getId());
        assertEquals(new BigDecimal("1000000"), resultado.get(999).getPrice());
        // El controller delegó EXACTAMENTE una vez en el servicio.
        verify(membershipPlanService, times(1)).findAll();
    }
}
