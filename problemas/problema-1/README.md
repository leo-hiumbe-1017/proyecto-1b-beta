# Problema 1: Módulo Geométrico-Vectorial

## Enunciado y propósito
Automatizar el cálculo de los incrementos en los ejes X y Y y la magnitud del vector formado entre dos puntos P1(x1, y1) y P2(x2, y2) del plano cartesiano, evitando errores manuales con números negativos, decimales o magnitudes grandes.

## Entradas y salidas
- **Entradas:**
  - `P1`: Cadena con formato `x1,y1` (números reales positivos, negativos o decimales separados por coma).
  - `P2`: Cadena con formato `x2,y2` (números reales separados por coma).
  - `var_cont1`: Entero (`1` para realizar otra operación, `0` para finalizar).
- **Salidas:**
  - Coordenadas registradas de P1 y P2, incremento en X, incremento en Y y magnitud del vector en unidades (a 2 decimales).
  - Aviso de error si el incremento en X es 0 al validar la pendiente.

## Procedimiento de solución
1. Leer P1 y P2 como texto y dividir cada cadena por la coma (`,`) para convertir las coordenadas a `double`.
2. Calcular los incrementos: `deltax = x2 - x1` y `deltay = y2 - y1`.
3. Validar división entre cero: si `deltax == 0`, mostrar aviso y asignar `m = 0.0`; en caso contrario, calcular `m = deltay / deltax`.
4. Calcular la magnitud del vector: `distancia = Math.sqrt(Math.pow(deltax, 2) + Math.pow(deltay, 2))`.
5. Mostrar el bloque de resultados y preguntar si se desea repetir el cálculo.

## Instrucciones de compilación y ejecución
Desde la raíz del repositorio en Git Bash:

    javac problemas/problema-1/src/Problema1.java
    java -cp problemas/problema-1/src Problema1

### Ejemplo explicado
Si se ingresa `9.99,6.867` para P1 y `25.26,132` para P2:

    * COORDENADAS P1:            (9.99 , 6.867)
    * COORDENADAS P2:            (25.26 , 132.0)
    * INCREMENTO EN X:           15.27
    * INCREMENTO EN Y:           125.13
    * MAGNITUD DEL VECTOR:       126.06 UNIDADES

## Pruebas manuales
Consulta los diez casos verificados en [pruebas/casos-prueba.md](pruebas/casos-prueba.md).
