package co.edu.cue.envios;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;


@ExtendWith(MockitoExtension.class)
class ServicioEnviosTest {

    @Mock
    private RepositorioClientes clientes;

    @Mock
    private CalculadoraTarifa calculadora;

    @Mock
    private Notificador notificador;

    @InjectMocks
    private ServicioEnvios servicio;



@Test
void registraClienteExistente() {

    Cliente cliente = new Cliente(
        "123", "Juan", "juan@gmail.com", 3);

    when(clientes.buscarPorDocumento("123"))
        .thenReturn(Optional.of(cliente));

    when(calculadora.calcular(5, Zona.LOCAL, false, 3))
        .thenReturn(8000);

    int resultado = servicio.registrarEnvio(
        "123", 5, Zona.LOCAL, false);

    assertThat(resultado).isEqualTo(8000);

    verify(clientes).registrarEnvio("123");

    verify(notificador).enviar(
        "juan@gmail.com",
        "Su envío fue registrado. Valor a pagar: $8000");
}

@Test
void rechazaClienteInexistente() {

    when(clientes.buscarPorDocumento("123"))
        .thenReturn(Optional.empty());

    assertThatThrownBy(() ->
        servicio.registrarEnvio("123", 5, Zona.LOCAL, false))
        .isInstanceOf(ClienteNoEncontradoException.class)
        .hasMessage("No existe un cliente con documento 123");

    verify(clientes, never()).registrarEnvio("123");

    verifyNoInteractions(calculadora, notificador);
}

@Test
void rechazaPesoInvalido() {

    Cliente cliente = new Cliente(
        "123", "Juan", "juan@gmail.com", 3);

    when(clientes.buscarPorDocumento("123"))
        .thenReturn(Optional.of(cliente));

    when(calculadora.calcular(0, Zona.LOCAL, false, 3))
        .thenThrow(new IllegalArgumentException(
            "El peso debe ser mayor que 0 y máximo de 30 kg"));

    assertThatThrownBy(() ->
        servicio.registrarEnvio("123", 0, Zona.LOCAL, false))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("El peso debe ser mayor que 0 y máximo de 30 kg");

    verify(clientes, never()).registrarEnvio("123");

    verifyNoInteractions(notificador);
}

@Test
void utilizaEnviosDelMesDelCliente() {

    // Verifica que la calculadora recibe los envíos del cliente.

    Cliente cliente = new Cliente(
        "123", "Juan", "juan@gmail.com", 15);

    when(clientes.buscarPorDocumento("123"))
        .thenReturn(Optional.of(cliente));

    servicio.registrarEnvio("123", 5, Zona.LOCAL, false);

    verify(calculadora).calcular(5, Zona.LOCAL, false, 15);
}
}
