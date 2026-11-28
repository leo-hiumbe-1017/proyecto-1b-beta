# Problema 2: Módulo Lógico-Financiero (Evaluador de Impuestos)

## Enunciado y propósito
Determinar de forma automática la categoría fiscal, el porcentaje de impuesto aplicable (0%, 8% o 16%), el monto del impuesto y el importe total a pagar en la compra de equipo tecnológico, evaluando dos proposiciones lógicas relacionadas con subsidios educativos.

## Entradas y salidas
- **Entradas:**
  - `con1` ($p$): Entero (`1` si el comprador es estudiante acreditado, `0` en caso contrario). Validado en rango `0` a `1`.
  - `con2` ($q$): Entero (`1` si el equipo pertenece al catálogo educativo, `0` en caso contrario). Validado en rango `0` a `1`.
  - `costo`: Número real positivo (`double`) correspondiente al precio base del equipo.
  - `var_cont2`: Entero (`1` para realizar otra operación, `0` para salir).
- **Salidas:**
  - Costo base, categoría (`IMP. REDUCIDO` o `IMP. GENERAL`), porcentaje aplicado (`0%`, `8%` o `16%`), monto del impuesto e importe total a 2 decimales.

## Procedimiento de solución
Se evalúa la tabla de verdad de las proposiciones $p$ (`con1`) y $q$ (`con2`):

| $p$ (Estudiante) | $q$ (Catálogo educativo) | Regla lógica | Tasa de impuesto |
| :---: | :---: | :--- | :---: |
| 1 (V) | 1 (V) | $p \land q$ | **0%** (Exención) |
| 1 (V) | 0 (F) | $(p \land \neg q) \lor (\neg p \land q)$ | **8%** (Reducido) |
| 0 (F) | 1 (V) | $(p \land \neg q) \lor (\neg p \land q)$ | **8%** (Reducido) |
| 0 (F) | 0 (F) | $\neg p \land \neg q$ | **16%** (General) |

Con la tasa seleccionada:
- impuesto = costo * tasa
- importe_total = costo + impuesto

## Explicación de las partes principales del programa
- **Validación de entradas binarias (`do-while`):** Si el usuario captura un número menor que `0` o mayor que `1` en `con1` o `con2`, solicita nuevamente el valor hasta que sea válido.
- **Evaluación proposicional (`if` con `&&` y `||`):** Clasifica exactamente en uno de los tres tramos fiscales.
- **Formato financiero (`System.out.printf`):** Muestra montos con dos decimales.

## Instrucciones de compilación y ejecución
Desde la raíz del repositorio en Git Bash:

    javac problemas/problema-2/src/Problema2.java
    java -cp problemas/problema-2/src Problema2

### Ejemplo explicado
Si se ingresa `con1 = 0`, `con2 = 0` y `costo = 4000`:
- Como ninguna condición se cumple, aplica tasa general de **16%**.
- impuesto = 4000 * 0.16 = 640.00
- importe_total = 4000 + 640 = 4640.00

Salida esperada en consola:

    * COSTO:                     4000.00
    * CATEGORIA:                 IMP. GENERAL
    * IMPUESTO:                  16%
    * TOTAL IMPUESTO:            640.00
    * IMPORTE TOTAL:             4640.00

## Pruebas manuales
Consulta los diez casos verificados en [pruebas/casos-prueba.md](pruebas/casos-prueba.md).
