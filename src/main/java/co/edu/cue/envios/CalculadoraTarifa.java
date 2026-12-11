package co.edu.cue.envios;

public class CalculadoraTarifa {

    public static final double PESO_MAXIMO = 30;
    public static final int KILOS_INCLUIDOS = 5;
    public static final int VALOR_KILO_ADICIONAL = 1_500;
    public static final int ENVIOS_CLIENTE_FRECUENTE = 10;
    public static final int PORCENTAJE_DESCUENTO = 10;
    public static final int limiteInferior = 100_000;
    public static final int seguroMinimo = 3_000;
    public static final int seguroMaximo = 40_000;
    public static final int dividendoSeguro = 50;

    public int calcular(double pesoKg, Zona zona, boolean express, int enviosDelMes) {
        if (pesoKg <= 0 || pesoKg > PESO_MAXIMO) {
            throw new IllegalArgumentException("El peso debe ser mayor que 0 y máximo de 30 kg");
        }
        if (zona == null) {
            throw new IllegalArgumentException("La zona es obligatoria");
        }
        if (enviosDelMes < 0) {
            throw new IllegalArgumentException("Los envíos del mes no pueden ser negativos");
        }

        int total = zona.getTarifaBase();

        if (pesoKg > KILOS_INCLUIDOS) {
            int kilosAdicionales = (int) (pesoKg - KILOS_INCLUIDOS);
            total += kilosAdicionales * VALOR_KILO_ADICIONAL;
        }

        if (express) {
            total = total * 3 / 2;
        }

        if (enviosDelMes > ENVIOS_CLIENTE_FRECUENTE) { 
            total = total * (100 - PORCENTAJE_DESCUENTO) / 100;
        }

        return total;
    }

    public int calcularSeguro(int ValorDeclarado) {
        if (ValorDeclarado < 0) {
            throw new IllegalArgumentException("El valor declarado no puede ser negativo");
        }

        if (ValorDeclarado <= limiteInferior){
            return 0;
     }
     int seguro = ValorDeclarado / dividendoSeguro;
     if(seguro < seguroMinimo){
         return seguroMinimo;
     } 
    if(seguro > seguroMaximo){
         return seguroMaximo;
     }
     return seguro;
    }   

}