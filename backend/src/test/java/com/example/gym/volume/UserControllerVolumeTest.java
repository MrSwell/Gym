package com.example.gym.volume;

import com.example.gym.controller.UserController;
import com.example.gym.model.MembershipPlan;
import com.example.gym.model.User;
import com.example.gym.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// =====================================================================
// PRUEBAS DE VOLUMEN del UserController.
// ¿Qué prueban? Que el controller aguante CANTIDADES GRANDES de datos
// sin romperse ni perder registros. La "masa" es la variable estresada:
// 1.000 inserciones seguidas y un listado de 10.000 filas.
//
// Sigue siendo un test rápido con mocks (la base de datos real ni se
// entera), por eso el tiempo que se imprime es solo indicativo: sirve
// para comparar y notar si crece de forma desproporcionada al crecer el
// volumen, no para certificar rendimiento.
// =====================================================================
@ExtendWith(MockitoExtension.class)
public class UserControllerVolumeTest {

    @InjectMocks
    private UserController userController;

    @Mock
    private UserService userService;

    private final MembershipPlan planSimulado = crearPlan(1L, "DAY", "7000", true);

    private User crearUsuarioSimulado(Long documento, String nombre) {
        User usuario = new User();
        usuario.setDocumentNumber(documento);
        usuario.setName(nombre);
        usuario.setEmail("usuario" + documento + "@mail.com");
        usuario.setAge(33);
        usuario.setMembershipPlan(planSimulado);
        return usuario;
    }

    private MembershipPlan crearPlan(Long id, String name, String price, Boolean active) {
        MembershipPlan plan = new MembershipPlan(name, new BigDecimal(price), active);
        plan.setId(id);
        return plan;
    }

  
    @Test
    public void pruebaVolumenCrearMilUsuarios() {
      
        when(userService.create(any(User.class)))
                .thenAnswer(invocacion -> invocacion.getArgument(0));

        long inicio = System.nanoTime();
        ResponseEntity<User> ultimaRespuesta = null;
        for (long i = 1; i <= 1000; i++) {
            ultimaRespuesta = userController.createUser(crearUsuarioSimulado(i, "User" + i));
        }

        // Log para conocer el timepo de la creacción de los registros
        long milisegundos = (System.nanoTime() - inicio) / 1_000_000;
        System.out.println("[VOLUMEN] Crear 1.000 usuarios tomó " + milisegundos + " ms");

        assertEquals(HttpStatus.CREATED, ultimaRespuesta.getStatusCode());
        assertEquals("User1000", ultimaRespuesta.getBody().getName());
        verify(userService, times(1000)).create(any(User.class));
    }

    @Test
    public void pruebaVolumenListarDiezMilUsuarios() {
        List<User> todosLosUsuarios = new ArrayList<>();
        for (long i = 1; i <= 10000; i++) {
            todosLosUsuarios.add(crearUsuarioSimulado(i, "User" + i));
        }
        when(userService.findAll()).thenReturn(todosLosUsuarios);

        List<User> resultado = userController.getAllUsers();

       
        assertEquals(10000, resultado.size());
        assertTrue(resultado.stream().allMatch(u -> u.getMembershipPlan() != null),
                "Todos los usuarios deben traer su plan de membresía");
        assertEquals("User10000", resultado.get(resultado.size() - 1).getName());
    }
}
