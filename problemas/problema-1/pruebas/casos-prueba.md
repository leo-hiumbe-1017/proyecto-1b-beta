# Casos de prueba manuales — Problema 1 (Módulo Geométrico-Vectorial)

**Criterio de comparación decimal:** El programa formatea las salidas con `%.2f` (redondeo a 2 cifras decimales). Se compara el cálculo manual redondeado a 2 decimales contra la salida de consola, aceptando coincidencia exacta a 2 cifras (`0.00` de diferencia).

| Caso | Entradas `P1(x1,y1)` y `P2(x2,y2)` | Cálculo manual | Esperado | Obtenido | Coincide |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `0,0` y `3,4` | $\Delta x=3-0=3$; $\Delta y=4-0=4$; $d=\sqrt{9+16}=5$ | $\Delta x=3.00$, $\Delta y=4.00$, $d=5.00$ | $\Delta x=3.00$, $\Delta y=4.00$, $d=5.00$ | Sí |
| 2 | `9.99,6.867` y `25.26,132` | $\Delta x=15.27$; $\Delta y=125.133$; $d=\sqrt{233.1729+15658.2677}=126.0613$ | $\Delta x=15.27$, $\Delta y=125.13$, $d=126.06$ | $\Delta x=15.27$, $\Delta y=125.13$, $d=126.06$ | Sí |
| 3 | `6,7` y `25.25,78` | $\Delta x=19.25$; $\Delta y=71$; $d=\sqrt{370.5625+5041}=73.5633$ | $\Delta x=19.25$, $\Delta y=71.00$, $d=73.56$ | $\Delta x=19.25$, $\Delta y=71.00$, $d=73.56$ | Sí |
| 4 | `9,8` y `3,-5` | $\Delta x=-6$; $\Delta y=-13$; $d=\sqrt{36+169}=14.3178$ | $\Delta x=-6.00$, $\Delta y=-13.00$, $d=14.32$ | $\Delta x=-6.00$, $\Delta y=-13.00$, $d=14.32$ | Sí |
| 5 | `87,99` y `10000,15867` | $\Delta x=9913$; $\Delta y=15768$; $d=\sqrt{346897393}=18625.1817$ | $\Delta x=9913.00$, $\Delta y=15768.00$, $d=18625.18$ | $\Delta x=9913.00$, $\Delta y=15768.00$, $d=18625.18$ | Sí |
| 6 | `10,20` y `20,26` | $\Delta x=10$; $\Delta y=6$; $d=\sqrt{100+36}=11.6619$ | $\Delta x=10.00$, $\Delta y=6.00$, $d=11.66$ | $\Delta x=10.00$, $\Delta y=6.00$, $d=11.66$ | Sí |
| 7 | `5,6` y `15,25` | $\Delta x=10$; $\Delta y=19$; $d=\sqrt{100+361}=21.4709$ | $\Delta x=10.00$, $\Delta y=19.00$, $d=21.47$ | $\Delta x=10.00$, $\Delta y=19.00$, $d=21.47$ | Sí |
| 8 | `30000,654321.654321` y `654321.654321,30000` | $\Delta x=624321.6543$; $\Delta y=-624321.6543$; $d=624321.6543\sqrt{2}=882924.1525$ | $\Delta x=624321.65$, $\Delta y=-624321.65$, $d=882924.15$ | $\Delta x=624321.65$, $\Delta y=-624321.65$, $d=882924.15$ | Sí |
| 9 | `7,35` y `13,24` | $\Delta x=6$; $\Delta y=-11$; $d=\sqrt{36+121}=12.5300$ | $\Delta x=6.00$, $\Delta y=-11.00$, $d=12.53$ | $\Delta x=6.00$, $\Delta y=-11.00$, $d=12.53$ | Sí |
| 10 | `67,13` y `43,40` | $\Delta x=-24$; $\Delta y=27$; $d=\sqrt{576+729}=36.1248$ | $\Delta x=-24.00$, $\Delta y=27.00$, $d=36.12$ | $\Delta x=-24.00$, $\Delta y=27.00$, $d=36.12$ | Sí |

## Registro de observaciones y depuración
- **Prueba de tipo de dato inválido (exploratoria):** Al ingresar letras (`a,b` y `c,d`), `Double.parseDouble` lanza `NumberFormatException` porque el alcance actual asume entradas numéricas válidas. Se documenta como limitación en la web y recomendación para versiones futuras.
- **Ajuste de espacios en entradas:** Se agregó `.trim()` al parsear las subcadenas de `split(",")` para aceptar correctamente entradas como `30000, 654321.654321` con espacio después de la coma.
