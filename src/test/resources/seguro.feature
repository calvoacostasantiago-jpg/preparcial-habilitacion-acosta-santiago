# language: es

Característica: Calcular el seguro del envío

  Escenario: Paquete sin cobro de seguro
    Dado un paquete con valor declarado de 100000
    Cuando calculo el seguro del envío
    Entonces el valor del seguro debe ser 0

  Escenario: Aplicar el seguro mínimo
    Dado un paquete con valor declarado de 100001
    Cuando calculo el seguro del envío
    Entonces el valor del seguro debe ser 3000