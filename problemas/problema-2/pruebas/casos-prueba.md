# Casos de prueba manuales — Problema 2 (Módulo Lógico-Financiero)

**Criterio de comparación decimal:** Las cifras monetarias se comparan redondeadas a 2 decimales (`%.2f`), aceptando coincidencia exacta (`0.00` de diferencia) con el cálculo manual previo.

| Caso | Entradas (`con1`, `con2`, `costo`) | Cálculo manual | Esperado | Obtenido | Coincide |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `0`, `0`, `4000` | Tasa 16%: 4000 * 0.16 = 640; 4000 + 640 = 4640 | 16%, Imp: 640.00, Total: 4640.00 | 16%, Imp: 640.00, Total: 4640.00 | Sí |
| 2 | `0`, `1`, `10000` | Tasa 8%: 10000 * 0.08 = 800; 10000 + 800 = 10800 | 8%, Imp: 800.00, Total: 10800.00 | 8%, Imp: 800.00, Total: 10800.00 | Sí |
| 3 | `1`, `0`, `10800` | Tasa 8%: 10800 * 0.08 = 864; 10800 + 864 = 11664 | 8%, Imp: 864.00, Total: 11664.00 | 8%, Imp: 864.00, Total: 11664.00 | Sí |
| 4 | `1`, `1`, `500` | Tasa 0%: 500 * 0 = 0; 500 + 0 = 500 | 0%, Imp: 0.00, Total: 500.00 | 0%, Imp: 0.00, Total: 500.00 | Sí |
| 5 | `0`, `1`, `15867` | Tasa 8%: 15867 * 0.08 = 1269.36; 15867 + 1269.36 = 17136.36 | 8%, Imp: 1269.36, Total: 17136.36 | 8%, Imp: 1269.36, Total: 17136.36 | Sí |
| 6 | `0`, `1`, `121212.121212` | Tasa 8%: 9696.9697 -> 9696.97; Total: 130909.0909 -> 130909.09 | 8%, Imp: 9696.97, Total: 130909.09 | 8%, Imp: 9696.97, Total: 130909.09 | Sí |
| 7 | `0`, `0`, `1234567898765.67` | Tasa 16%: 197530863802.5072; Total: 1432098762568.1772 | 16%, Imp: 197530863802.51, Total: 1432098762568.18 | 16%, Imp: 197530863802.51, Total: 1432098762568.18 | Sí |
| 8 | `1`, `1`, `30000` | Tasa 0%: 30000 * 0 = 0; 30000 + 0 = 30000 | 0%, Imp: 0.00, Total: 30000.00 | 0%, Imp: 0.00, Total: 30000.00 | Sí |
| 9 | `0`, `1`, `24999` | Tasa 8%: 24999 * 0.08 = 1999.92; 24999 + 1999.92 = 26998.92 | 8%, Imp: 1999.92, Total: 26998.92 | 8%, Imp: 1999.92, Total: 26998.92 | Sí |
| 10 | `0`, `0`, `134340` | Tasa 16%: 134340 * 0.16 = 21494.40; 134340 + 21494.40 = 155834.40 | 16%, Imp: 21494.40, Total: 155834.40 | 16%, Imp: 21494.40, Total: 155834.40 | Sí |

## Registro de observaciones y depuración
- Las cuatro combinaciones posibles de la tabla de verdad (`0,0`, `0,1`, `1,0` y `1,1`) se verificaron sin discrepancias.
- Al ingresar valores fuera de rango en `con1` o `con2` (por ejemplo `2` o `-1`), el ciclo de validación rechaza correctamente el dato y vuelve a solicitarlo.
