package com.example.gym.functional;

import com.example.gym.controller.MembershipPlanController;
import com.example.gym.exception.ResourceNotFoundException;
import com.example.gym.model.MembershipPlan;
import com.example.gym.service.MembershipPlanService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// =====================================================================
// PRUEBAS FUNCIONALES del MembershipPlanController: el comportamiento
// esperado de los endpoints de planes (listar los 4 por defecto, pedir
// uno por id, y que un id inexistente explote con 404).
// (El test de volumen está en /volume).
// =====================================================================
@ExtendWith(MockitoExtension.class)
public class MembershipPlanControllerFunctionalTest {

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
    public void pruebaListarPlanesPorDefecto() {
        when(membershipPlanService.findAll()).thenReturn(List.of(
                crearPlan(1L, "DAY", "7000", true),
                crearPlan(2L, "BIWEEKLY", "30000", true),
                crearPlan(3L, "MONTHLY", "65000", true),
                crearPlan(4L, "YEARLY", "350000", true)));

        List<MembershipPlan> resultado = membershipPlanController.getAllPlans();

        // Assertions: 4 planes, con el orden y los precios exactos.
        assertEquals(4, resultado.size());
        assertEquals("DAY", resultado.get(0).getName());
        assertEquals(new BigDecimal("7000"), resultado.get(0).getPrice());
        assertEquals("YEARLY", resultado.get(3).getName());
        assertEquals(new BigDecimal("350000"), resultado.get(3).getPrice());
        // Todos los planes por defecto deben estar activos.
        assertFalse(resultado.stream().anyMatch(p -> !p.getActive()));
    }

    @Test
    public void pruebaBuscarPlanPorId() {
        MembershipPlan planSimulado = crearPlan(3L, "MONTHLY", "65000", true);
        when(membershipPlanService.findById(3L)).thenReturn(planSimulado);

        MembershipPlan resultado = membershipPlanController.getById(3L);

        assertEquals("MONTHLY", resultado.getName());
        assertEquals(new BigDecimal("65000"), resultado.getPrice());
    }

    @Test
    public void pruebaPlanNoExiste() {
        when(membershipPlanService.findById(999L))
                .thenThrow(new ResourceNotFoundException("Membership plan with id 999 not found"));

        assertThrows(ResourceNotFoundException.class,
                () -> membershipPlanController.getById(999L));
    }
}
