package co.edu.cue.envios;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class SeguroTest {

    private final CalculadoraTarifa calculadora = new CalculadoraTarifa();

    @ParameterizedTest
    @CsvSource({
        "100000, 0",
        "100001, 3000",
        "150000, 3000",
        "1000000, 20000",
        "2500000, 40000"
    })
    void calculaSeguro(int valorDeclarado, int esperado) {
        assertThat(calculadora.calcularSeguro(valorDeclarado))
            .isEqualTo(esperado);
    }

    @Test
    void rechazaValorNegativo() {
        assertThatThrownBy(() -> calculadora.calcularSeguro(-1))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("El valor declarado no puede ser negativo");
    }
}
