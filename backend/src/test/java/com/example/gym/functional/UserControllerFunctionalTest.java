package com.example.gym.functional;

import com.example.gym.controller.UserController;
import com.example.gym.exception.ResourceNotFoundException;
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class UserControllerFunctionalTest {

    // El controller real que se está probando; Mockito le inyecta el mock.
    @InjectMocks
    private UserController userController;

    // Simulacro del servicio: sin base de datos, responde lo programado.
    @Mock
    private UserService userService;

    // ---------- Datos de apoyo ----------

    // Plan con los mismos valores que siembra data.sql (id 1 = DAY, $7.000)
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

    // ---------- Pruebas ----------

    @Test
    public void pruebaBuscarPorDocumento() {
        User usuarioSimulado = crearUsuarioSimulado(1019288334L, "David");
        when(userService.findByDocumentNumber(1019288334L)).thenReturn(usuarioSimulado);

        User resultado = userController.getByDocumentNumber(1019288334L);

        // AFIRMAR: la respuesta corresponde a lo esperado
        assertNotNull(resultado);
        assertEquals(1019288334L, resultado.getDocumentNumber());
        assertEquals("David", resultado.getName());
    }

    @Test
    public void pruebaUsuarioNoExiste() {
      
        when(userService.findByDocumentNumber(999999999L))
                .thenThrow(new ResourceNotFoundException("User not found"));

      
        assertThrows(ResourceNotFoundException.class,
                () -> userController.getByDocumentNumber(999999999L));
    }

    @Test
    public void pruebaCrearUsuario() {
        // El mock simula el guardado: devuelve el mismo objeto recibido.
        User usuarioNuevo = crearUsuarioSimulado(555000111L, "Maria");
        when(userService.create(any(User.class))).thenReturn(usuarioNuevo);

        ResponseEntity<User> respuesta = userController.createUser(usuarioNuevo);

        // Regla del POST exitoso: HTTP 201 Created (no 200).
        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertNotNull(respuesta.getBody());
        assertEquals("Maria", respuesta.getBody().getName());
    }

    @Test
    public void pruebaActualizarUsuario() {
        // Cambia la edad y la membresía (id 3 = MONTHLY, $65.000).
        User usuarioActualizado = crearUsuarioSimulado(1019288334L, "David");
        usuarioActualizado.setAge(34);
        usuarioActualizado.setMembershipPlan(crearPlan(3L, "MONTHLY", "65000", true));
        when(userService.update(1019288334L, usuarioActualizado)).thenReturn(usuarioActualizado);

        User resultado = userController.updateUser(1019288334L, usuarioActualizado);

     
        assertEquals(34, resultado.getAge());
        assertEquals("MONTHLY", resultado.getMembershipPlan().getName());
    }

    @Test
    public void pruebaEliminarUsuario() {
        ResponseEntity<Void> respuesta = userController.deleteUser(1019288334L);

        
        assertEquals(HttpStatus.NO_CONTENT, respuesta.getStatusCode());
        verify(userService, times(1)).delete(1019288334L);
    }

    @Test
    public void pruebaListarUsuarios() {
        List<User> usuarios = List.of(
                crearUsuarioSimulado(1L, "Uno"),
                crearUsuarioSimulado(2L, "Dos"),
                crearUsuarioSimulado(3L, "Tres"));
        when(userService.findAll()).thenReturn(usuarios);

        List<User> resultado = userController.getAllUsers();

        assertEquals(3, resultado.size());
        assertEquals("Uno", resultado.get(0).getName());
    }
}
