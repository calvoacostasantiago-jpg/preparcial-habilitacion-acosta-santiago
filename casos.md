#parte1. diseño de casos de prueba
## 1.1 cñase de equivalencia

| Variable | Clase | Válida | Valor |
|---|---|---|---|
| Peso | peso <= 0 | No | -2 |
| Peso | 0 < peso <= 5 | Sí | 3 |
| Peso | 5 < peso <= 30 | Sí | 15 |
| Peso | peso > 30 | No | 35 |
| Envíos | envios < 0 | No | -3 |
| Envíos | 0 <= envios < 10 | Sí | 5 |
| Envíos | envios >= 10 | Sí | 15 |

## 1.2 Valores límite

| Variable | Límite | Antes | Exacto | Después |
|---|---|---|---|---|
| Peso | 0 | -0.1 | 0 | 0.1 |
| Peso | 5 | 4.9 | 5 | 5.1 |
| Peso | 30 | 29.9 | 30 | 30.1 |
| Envíos | 0 | -1 | 0 | 1 |
| Envíos | 10 | 9 | 10 | 11 |

## 1.3 Casos de prueba

| ID | Peso | Zona | Express | Envíos del mes | Esperado | Regla |
|---|---|---|---|---|---|---|
| CP01 | 8 | REGIONAL | Sí | 3 | 29250 | R2, R3, R4 |
| CP02 | 3 | LOCAL | No | 0 | 8000 | R2 |
| CP03 | 5 | NACIONAL | No | 0 | 25000 | R2, R3 |
| CP04 | 5.2 | LOCAL | No | 0 | 9500 | R3 |
| CP05 | 7.5 | REGIONAL | No | 0 | 19500 | R3 |
| CP06 | 5 | LOCAL | No | 10 | 7200 | R5 |
| CP07 | 5 | LOCAL | Sí | 11 | 10800 | R4, R5 |
| CP08 | 30 | NACIONAL | No | 0 | 62500 | R1, R3 |