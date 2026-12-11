package co.edu.cue.envios;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
class CalculadoraTarifaTest {

    private final CalculadoraTarifa calculadora = new CalculadoraTarifa();

    @ParameterizedTest(name = "{0} kg, {1}, express={2}, {3} envíos -> {4}")
    @CsvSource({
        "8, REGIONAL, true, 3, 29250",
        "3, LOCAL, false, 0, 8000",
        "5, NACIONAL, false, 0, 25000",
        "5.2, LOCAL, false, 0, 9500",
        "7.5, REGIONAL, false, 0, 19500",
        "5, LOCAL, false, 10, 7200",
        "5, LOCAL, true, 11, 10800",
        "30, NACIONAL, false, 0, 62500"
    })
    void calculaElValorDelEnvio(double peso, Zona zona, boolean express, int envios, int esperado) {
        assertThat(calculadora.calcular(peso, zona, express, envios)).isEqualTo(esperado);
    }

    @Test
    void RechazaPesoCero() {
        assertThatThrownBy(() -> calculadora.calcular(0, Zona.LOCAL, false, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El peso debe ser mayor que 0 y máximo de 30 kg");
    }

    @Test
    void RechazaPesoMayorAlMaximo() {
        assertThatThrownBy(() -> calculadora.calcular(31, Zona.LOCAL, false, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El peso debe ser mayor que 0 y máximo de 30 kg");
    }

    @Test
    void RechazaEnviosNegativos() {
        assertThatThrownBy(() -> calculadora.calcular(5, Zona.LOCAL, false, -1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Los envíos del mes no pueden ser negativos");
    }
}