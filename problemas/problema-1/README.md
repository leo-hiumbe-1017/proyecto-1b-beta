# Problema 1: Módulo Geométrico-Vectorial

## Enunciado y propósito
Automatizar el cálculo de los incrementos en los ejes $X$ y $Y$ y la magnitud del vector formado entre dos puntos $P_1(x_1, y_1)$ y $P_2(x_2, y_2)$ del plano cartesiano, evitando errores manuales con números negativos, decimales o magnitudes grandes.

## Entradas y salidas
- **Entradas:**
  - `P1`: Cadena con formato `x1,y1` (números reales positivos, negativos o decimales separados por coma).
  - `P2`: Cadena con formato `x2,y2` (números reales separados por coma).
  - `var_cont1`: Entero (`1` para realizar otra operación, `0` para finalizar).
- **Salidas:**
  - Coordenadas registradas de $P_1$ y $P_2$.
  - Incremento en $X$ ($\Delta x$) a 2 decimales.
  - Incremento en $Y$ ($\Delta y$) a 2 decimales.
  - Magnitud del vector en unidades a 2 decimales.
  - Aviso de error si $\Delta x = 0$ al validar la pendiente.

## Procedimiento de solución
1. Leer $P_1$ y $P_2$ como texto y dividir cada cadena por la coma (`,`) para convertir las coordenadas a `double`.
2. Calcular los incrementos:
   - $\Delta x = x_2 - x_1$
   - $\Delta y = y_2 - y_1$
3. Validar división entre cero: si $\Delta x = 0$, mostrar aviso de que no se puede calcular la pendiente y asignar $m = 0.0$; en caso contrario, calcular $m = \Delta y / \Delta x$.
4. Calcular la magnitud del vector mediante la fórmula de distancia euclidiana:
   - $d = \sqrt{(\Delta x)^2 + (\Delta y)^2}$
5. Mostrar el bloque de resultados y preguntar si se desea repetir el cálculo.

## Explicación de las partes principales del programa
- **Lectura y separación (`split(",")` + `Double.parseDouble`):** Permite capturar el par ordenado en una sola línea y extraer `x` e `y` limpiando espacios con `.trim()`.
- **Validación condicional (`if (deltax == 0)`):** Evita una división entre cero al evaluar la pendiente.
- **Cálculo vectorial (`Math.sqrt` y `Math.pow`):** Obtiene la magnitud del vector.
- **Ciclo `do-while`:** Permite ejecutar múltiples casos sin reiniciar el programa.

## Instrucciones de compilación y ejecución
Desde la raíz del repositorio en Git Bash:

```bash
javac problemas/problema-1/src/Problema1.java
java -cp problemas/problema-1/src Problema1
cat << 'EOF' > problemas/problema-1/README.md
# Problema 1: Módulo Geométrico-Vectorial

## Enunciado y propósito
Automatizar el cálculo de los incrementos en los ejes $X$ y $Y$ y la magnitud del vector formado entre dos puntos $P_1(x_1, y_1)$ y $P_2(x_2, y_2)$ del plano cartesiano, evitando errores manuales con números negativos, decimales o magnitudes grandes.

## Entradas y salidas
- **Entradas:**
  - `P1`: Cadena con formato `x1,y1` (números reales positivos, negativos o decimales separados por coma).
  - `P2`: Cadena con formato `x2,y2` (números reales separados por coma).
  - `var_cont1`: Entero (`1` para realizar otra operación, `0` para finalizar).
- **Salidas:**
  - Coordenadas registradas de $P_1$ y $P_2$.
  - Incremento en $X$ ($\Delta x$) a 2 decimales.
  - Incremento en $Y$ ($\Delta y$) a 2 decimales.
  - Magnitud del vector en unidades a 2 decimales.
  - Aviso de error si $\Delta x = 0$ al validar la pendiente.

## Procedimiento de solución
1. Leer $P_1$ y $P_2$ como texto y dividir cada cadena por la coma (`,`) para convertir las coordenadas a `double`.
2. Calcular los incrementos:
   - $\Delta x = x_2 - x_1$
   - $\Delta y = y_2 - y_1$
3. Validar división entre cero: si $\Delta x = 0$, mostrar aviso de que no se puede calcular la pendiente y asignar $m = 0.0$; en caso contrario, calcular $m = \Delta y / \Delta x$.
4. Calcular la magnitud del vector mediante la fórmula de distancia euclidiana:
   - $d = \sqrt{(\Delta x)^2 + (\Delta y)^2}$
5. Mostrar el bloque de resultados y preguntar si se desea repetir el cálculo.

## Explicación de las partes principales del programa
- **Lectura y separación (`split(",")` + `Double.parseDouble`):** Permite capturar el par ordenado en una sola línea y extraer `x` e `y` limpiando espacios con `.trim()`.
- **Validación condicional (`if (deltax == 0)`):** Evita una división entre cero al evaluar la pendiente.
- **Cálculo vectorial (`Math.sqrt` y `Math.pow`):** Obtiene la magnitud del vector.
- **Ciclo `do-while`:** Permite ejecutar múltiples casos sin reiniciar el programa.

## Instrucciones de compilación y ejecución
Desde la raíz del repositorio en Git Bash:

```bash
javac problemas/problema-1/src/Problema1.java
java -cp problemas/problema-1/src Problema1
```

## Ejemplo explicado
Si se ingresa `9.99,6.867` para $P_1$ y `25.26,132` para $P_2$:
- $\Delta x = 25.26 - 9.99 = 15.27$
- $\Delta y = 132 - 6.867 = 125.133 \approx 125.13$
- Magnitud: $\sqrt{15.27^2 + 125.133^2} = \sqrt{15891.4406} \approx 126.06\text{ unidades}$

Salida esperada en consola:

```plaintext
* COORDENADAS P1:         (9.99 , 6.867)
* COORDENADAS P2:         (25.26 , 132.0)
* INCREMENTO EN X:        15.27
* INCREMENTO EN Y:        125.13
* MAGNITUD DEL VECTOR:    126.06 unidades
```
