## DEF-01
- Título: Cobro incorrecto de kilos adicionales con decimales.
- Regla que incumple: R3.
- Datos de entrada: 5.2 kg, LOCAL, false, 0 envíos.
- Resultado esperado: 9500.
- Resultado obtenido: 8000.
- Severidad: Alta, porque afecta el cálculo de las tarifas.
- Prioridad: Alta, porque genera pérdidas económicas para la empresa.
- Evidencia: CalculadoraTarifaTest.calculaElValorDelEnvio, CP04 y CP05.
- Causa probable: La conversión a int elimina los decimales en la siguiente línea:


## DEF-02

- Título: No aplica descuento con exactamente 10 envíos.
- Regla que incumple: R5.
- Datos de entrada: 5 kg, LOCAL, false, 10 envíos.
- Resultado esperado: 7200.
- Resultado obtenido: 8000.
- Severidad: Alta, porque genera cobros incorrectos al cliente.
- Prioridad: Alta, porque afecta la satisfacción del cliente y debe corregirse antes de producción.
- Evidencia: CalculadoraTarifaTest.calculaElValorDelEnvio, CP06.
- Causa probable: Se utiliza el operador mayor que (>) en lugar de mayor o igual (>=).
